import Capacitor
import Foundation
import LocalAuthentication

private let kMissingFaceIDUsageEntry = "The device supports Face ID, but NSFaceIDUsageDescription is not in Info.plist."

@objc(BiometricAuthNative)
public class BiometricAuthNative: CAPPlugin, CAPBridgedPlugin {
  public let identifier = "BiometricAuthNative"
  public let jsName = "BiometricAuthNative"
  public let pluginMethods: [CAPPluginMethod] = [
    .init(#selector(checkBiometry)),
    .init(#selector(internalAuthenticate))
  ]

  let biometryErrorCodeMap: [Int: String] = [
    0: "",
    LAError.appCancel.rawValue: "appCancel",
    LAError.authenticationFailed.rawValue: "authenticationFailed",
    LAError.invalidContext.rawValue: "invalidContext",
    LAError.notInteractive.rawValue: "notInteractive",
    LAError.passcodeNotSet.rawValue: "passcodeNotSet",
    LAError.systemCancel.rawValue: "systemCancel",
    LAError.userCancel.rawValue: "userCancel",
    LAError.userFallback.rawValue: "userFallback",
    LAError.biometryLockout.rawValue: "biometryLockout",
    LAError.biometryNotAvailable.rawValue: "biometryNotAvailable",
    LAError.biometryNotEnrolled.rawValue: "biometryNotEnrolled"
  ]

  /**
   * Plugin call checkBiometry()
   */
  @objc func checkBiometry(_ call: CAPPluginCall) {
    let context = LAContext()
    var availableError: NSError?
    var available = context.canEvaluatePolicy(.deviceOwnerAuthenticationWithBiometrics, error: &availableError)
    let deviceIsSecure = context.canEvaluatePolicy(.deviceOwnerAuthentication, error: nil)
    var reason = ""
    var errorCode = ""

    if available {
      if isMissingFaceIDUsageEntry(context) {
        available = false
        reason = kMissingFaceIDUsageEntry
        errorCode = biometryErrorCodeMap[LAError.biometryNotAvailable.rawValue] ?? ""
      }
    } else if let error = availableError {
      // If we get a reason from the system, return it
      reason = error.localizedDescription

      if let failureReason = error.localizedFailureReason {
        reason = "\(reason): \(failureReason)"
      }

      errorCode = biometryErrorCodeMap[error.code] ?? biometryErrorCodeMap[LAError.biometryNotAvailable.rawValue] ?? ""
    }

    let biometryType = reportedBiometryType(context)
    var types = JSArray()

    if biometryType != .none {
      types.append(biometryType.rawValue)
    }

    call.resolve([
      "isAvailable": available,
      "strongBiometryIsAvailable": available,
      "biometryType": biometryType.rawValue,
      "biometryTypes": types,
      "deviceIsSecure": deviceIsSecure,
      "reason": reason,
      "code": errorCode,
      "strongReason": reason,
      "strongCode": errorCode
    ])
  }

  /**
   * The raw value of Optic ID is the number that the plugin's BiometryType enum
   * uses for Android face authentication, so Optic ID is reported as Face ID.
   */
  private func reportedBiometryType(_ context: LAContext) -> LABiometryType {
    if #available(iOS 17.0, *), context.biometryType == .opticID {
      return .faceID
    }

    return context.biometryType
  }

  /**
   * True if evaluatePolicy() would present Face ID without NSFaceIDUsageDescription
   * in the app's Info.plist. The system kills an app that does that.
   * biometryType is only set once canEvaluatePolicy() has been called on the context.
   */
  private func isMissingFaceIDUsageEntry(_ context: LAContext) -> Bool {
    context.biometryType == .faceID && Bundle.main.infoDictionary?["NSFaceIDUsageDescription"] as? String == nil
  }

  /**
   * Plugin call internalAuthenticate()
   */
  @objc func internalAuthenticate(_ call: CAPPluginCall) {
    var reason: String

    // The reason must be non-nil and non-empty, otherwise evaluatePolicy() crashes.
    if let option = call.getString("reason"),
       !option.isEmpty {
      reason = option
    } else {
      reason = "Access requires authentication"
    }

    let context = LAContext()

    if context.canEvaluatePolicy(.deviceOwnerAuthenticationWithBiometrics, error: nil),
       isMissingFaceIDUsageEntry(context) {
      call.reject(kMissingFaceIDUsageEntry, biometryErrorCodeMap[LAError.biometryNotAvailable.rawValue])
      return
    }

    context.localizedFallbackTitle = call.getString("iosFallbackTitle")
    context.localizedCancelTitle = call.getString("cancelTitle")

    let allowDeviceCredential = call.getBool("allowDeviceCredential") ?? false
    let policy: LAPolicy = allowDeviceCredential ? .deviceOwnerAuthentication : .deviceOwnerAuthenticationWithBiometrics

    // If device credentials are allowed, change an empty fallback title
    // to nil to force the system default. An empty string will suppress
    // the fallback button, and that contradicts the purpose of the allowDeviceCredential flag.

    if allowDeviceCredential,
       let fallbackTitle = context.localizedFallbackTitle,
       fallbackTitle.isEmpty {
      context.localizedFallbackTitle = nil
    }

    context.evaluatePolicy(policy, localizedReason: reason) { success, error in
      DispatchQueue.main.async {
        if success {
          call.resolve()
        } else {
          let policyError = error as? LAError
          let code = policyError.flatMap { self.biometryErrorCodeMap[$0.code.rawValue] }
          call.reject(policyError?.localizedDescription ?? "An unknown error occurred.", code ?? "systemCancel")
        }
      }
    }
  }
}
