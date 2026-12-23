package com.aparajita.capacitor.biometricauth;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import androidx.activity.result.ActivityResult;
import androidx.annotation.NonNull;
import androidx.biometric.BiometricManager;
import androidx.biometric.BiometricPrompt;
import com.getcapacitor.JSArray;
import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.ActivityCallback;
import com.getcapacitor.annotation.CapacitorPlugin;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@SuppressLint("RestrictedApi")
@CapacitorPlugin(name = "BiometricAuthNative")
public class BiometricAuthNative extends Plugin {

  public static final String RESULT_TYPE = "type";
  public static final String RESULT_ERROR_CODE = "errorCode";
  public static final String RESULT_ERROR_MESSAGE = "errorMessage";
  public static final String TITLE = "androidTitle";
  public static final String SUBTITLE = "androidSubtitle";
  public static final String REASON = "reason";
  public static final String CANCEL_TITLE = "cancelTitle";
  public static final String BIOMETRIC_STRENGTH = "biometricStrength";
  public static final String DEVICE_CREDENTIAL = "allowDeviceCredential";
  public static final String CONFIRMATION_REQUIRED =
    "androidConfirmationRequired";
  // Maps BiometricPrompt.ERROR_* codes to string error codes
  private static final HashMap<Integer, String> biometryErrorCodeMap;
  private static final HashMap<BiometryType, String> biometryNameMap;
  private static final String INVALID_CONTEXT_ERROR = "invalidContext";

  static {
    biometryErrorCodeMap = new HashMap<>();
    biometryErrorCodeMap.put(BiometricPrompt.ERROR_CANCELED, "systemCancel");
    biometryErrorCodeMap.put(
      BiometricPrompt.ERROR_HW_NOT_PRESENT,
      "biometryNotAvailable"
    );
    biometryErrorCodeMap.put(
      BiometricPrompt.ERROR_HW_UNAVAILABLE,
      "biometryNotAvailable"
    );
    biometryErrorCodeMap.put(BiometricPrompt.ERROR_LOCKOUT, "biometryLockout");
    biometryErrorCodeMap.put(
      BiometricPrompt.ERROR_LOCKOUT_PERMANENT,
      "biometryLockout"
    );
    biometryErrorCodeMap.put(
      BiometricPrompt.ERROR_NEGATIVE_BUTTON,
      "userCancel"
    );
    biometryErrorCodeMap.put(
      BiometricPrompt.ERROR_NO_BIOMETRICS,
      "biometryNotEnrolled"
    );
    biometryErrorCodeMap.put(
      BiometricPrompt.ERROR_NO_DEVICE_CREDENTIAL,
      "noDeviceCredential"
    );
    biometryErrorCodeMap.put(
      BiometricPrompt.ERROR_NOT_ENABLED_FOR_APPS,
      "biometryNotAvailable"
    );
    biometryErrorCodeMap.put(BiometricPrompt.ERROR_NO_SPACE, "systemCancel");
    biometryErrorCodeMap.put(
      BiometricPrompt.ERROR_SECURITY_UPDATE_REQUIRED,
      "biometryNotAvailable"
    );
    biometryErrorCodeMap.put(
      BiometricPrompt.ERROR_SENSOR_PRIVACY_ENABLED,
      "biometryNotAvailable"
    );
    biometryErrorCodeMap.put(BiometricPrompt.ERROR_TIMEOUT, "systemCancel");
    biometryErrorCodeMap.put(
      BiometricPrompt.ERROR_UNABLE_TO_PROCESS,
      "systemCancel"
    );
    biometryErrorCodeMap.put(BiometricPrompt.ERROR_USER_CANCELED, "userCancel");
    biometryErrorCodeMap.put(BiometricPrompt.ERROR_VENDOR, "systemCancel");
  }

  static {
    biometryNameMap = new HashMap<>();
    // NONE is omitted, so that AuthActivity uses its default title.
    biometryNameMap.put(BiometryType.FINGERPRINT, "Fingerprint Authentication");
    biometryNameMap.put(BiometryType.FACE, "Face Authentication");
    biometryNameMap.put(BiometryType.IRIS, "Iris Authentication");
  }

  /**
   * The result of an intent is supposed to have the package name as a prefix.
   */
  static String resultExtraPrefix(Context context) {
    return context.getPackageName() + ".";
  }

  private int getAuthenticatorFromCall(PluginCall call) {
    int authenticator = BiometricManager.Authenticators.BIOMETRIC_WEAK;

    Integer value = call.getInt(
      "androidBiometryStrength",
      BiometryStrength.WEAK.getValue()
    );

    if (value != null && value == BiometryStrength.STRONG.getValue()) {
      authenticator = BiometricManager.Authenticators.BIOMETRIC_STRONG;
    }

    return authenticator;
  }

  /**
   * Check the device's availability and type of biometric authentication.
   */
  @PluginMethod
  public void checkBiometry(PluginCall call) {
    call.resolve(checkBiometry());
  }

  private JSObject checkBiometry() {
    JSObject result = new JSObject();
    BiometricManager manager = BiometricManager.from(getContext());

    // First check for weak biometry or better.
    int weakBiometryResult = manager.canAuthenticate(
      BiometricManager.Authenticators.BIOMETRIC_WEAK
    );

    setReasonAndCode(weakBiometryResult, false, result);

    result.put(
      "isAvailable",
      weakBiometryResult == BiometricManager.BIOMETRIC_SUCCESS
    );

    // Now check for strong biometry.
    int strongBiometryResult = manager.canAuthenticate(
      BiometricManager.Authenticators.BIOMETRIC_STRONG
    );

    setReasonAndCode(strongBiometryResult, true, result);

    result.put(
      "strongBiometryIsAvailable",
      strongBiometryResult == BiometricManager.BIOMETRIC_SUCCESS
    );

    List<BiometryType> biometryTypes = getDeviceBiometryTypes();
    result.put("biometryType", primaryBiometryType(biometryTypes).getType());

    JSArray returnTypes = new JSArray();

    for (BiometryType type : biometryTypes) {
      returnTypes.put(type.getType());
    }

    result.put("biometryTypes", returnTypes);

    KeyguardManager keyguardManager =
      (KeyguardManager) this.getContext().getSystemService(
        Context.KEYGUARD_SERVICE
      );

    if (keyguardManager != null) {
      result.put("deviceIsSecure", keyguardManager.isKeyguardSecure());
    } else {
      result.put("deviceIsSecure", false);
    }

    return result;
  }

  private static void setReasonAndCode(
    int canAuthenticateResult,
    boolean strong,
    JSObject result
  ) {
    String reason = "";
    String errorCode = "biometryNotAvailable";

    switch (canAuthenticateResult) {
      case BiometricManager.BIOMETRIC_SUCCESS:
        errorCode = "";
        break;
      case BiometricManager.BIOMETRIC_ERROR_HW_UNAVAILABLE:
        reason = "Biometry hardware is present, but currently unavailable.";
        break;
      case BiometricManager.BIOMETRIC_ERROR_NONE_ENROLLED:
        reason = "The user does not have any biometrics enrolled.";
        errorCode = "biometryNotEnrolled";
        break;
      case BiometricManager.BIOMETRIC_ERROR_NO_HARDWARE:
        reason = "There is no biometric hardware on this device.";
        break;
      case BiometricManager.BIOMETRIC_ERROR_LOCKOUT:
        reason = "Biometry is locked out because of too many failed attempts.";
        errorCode = "biometryLockout";
        break;
      case BiometricManager.BIOMETRIC_ERROR_NOT_ENABLED_FOR_APPS:
        reason = "The user has not enabled biometry for use by apps.";
        break;
      case BiometricManager.BIOMETRIC_ERROR_SECURITY_UPDATE_REQUIRED:
        reason =
          "The user can’t authenticate because a security vulnerability has been discovered with one or more hardware sensors.";
        break;
      case BiometricManager.BIOMETRIC_ERROR_UNSUPPORTED:
        reason =
          "The user can’t authenticate because the specified options are incompatible with the current Android version.";
        break;
      case BiometricManager.BIOMETRIC_STATUS_UNKNOWN:
        reason = "Unable to determine whether the user can authenticate.";
        break;
    }

    result.put(strong ? "strongReason" : "reason", reason);
    result.put(strong ? "strongCode" : "code", errorCode);
  }

  @NonNull
  private List<BiometryType> getDeviceBiometryTypes() {
    List<BiometryType> types = new ArrayList<>();
    PackageManager manager = getContext().getPackageManager();

    if (manager.hasSystemFeature(PackageManager.FEATURE_FINGERPRINT)) {
      types.add(BiometryType.FINGERPRINT);
    }

    if (manager.hasSystemFeature(PackageManager.FEATURE_FACE)) {
      types.add(BiometryType.FACE);
    }

    if (manager.hasSystemFeature(PackageManager.FEATURE_IRIS)) {
      types.add(BiometryType.IRIS);
    }

    return types;
  }

  @NonNull
  private static BiometryType primaryBiometryType(List<BiometryType> types) {
    return types.isEmpty() ? BiometryType.NONE : types.get(0);
  }

  /**
   * Prompt the user for biometric authentication.
   */
  @PluginMethod
  public void internalAuthenticate(final PluginCall call) {
    Intent intent = new Intent(getContext(), AuthActivity.class);

    // Pass the options to the activity.
    String title = biometryNameMap.get(
      primaryBiometryType(getDeviceBiometryTypes())
    );

    intent.putExtra(TITLE, call.getString(TITLE, title));
    intent.putExtra(SUBTITLE, call.getString(SUBTITLE));
    intent.putExtra(REASON, call.getString(REASON));
    intent.putExtra(CANCEL_TITLE, call.getString(CANCEL_TITLE));
    intent.putExtra(
      DEVICE_CREDENTIAL,
      call.getBoolean(DEVICE_CREDENTIAL, false)
    );
    intent.putExtra(BIOMETRIC_STRENGTH, getAuthenticatorFromCall(call));

    intent.putExtra(
      CONFIRMATION_REQUIRED,
      call.getBoolean(CONFIRMATION_REQUIRED, true)
    );

    startActivityForResult(call, intent, "authenticateResult");
  }

  @ActivityCallback
  protected void authenticateResult(PluginCall call, ActivityResult result) {
    int resultCode = result.getResultCode();

    // If the system canceled the activity, we might get RESULT_CANCELED in resultCode.
    // In that case return that immediately, because there won't be any data.
    if (resultCode == Activity.RESULT_CANCELED) {
      call.reject(
        "The system canceled authentication",
        biometryErrorCodeMap.get(BiometricPrompt.ERROR_CANCELED)
      );
      return;
    }

    // Convert the string result type to an enum.
    Intent data = result.getData();
    String prefix = resultExtraPrefix(getContext());
    String resultTypeName = null;

    if (data != null) {
      resultTypeName = data.getStringExtra(
        prefix + RESULT_TYPE
      );
    }

    if (resultTypeName == null) {
      call.reject(
        "Missing data in the result of the activity",
        INVALID_CONTEXT_ERROR
      );
      return;
    }

    BiometryResultType resultType;

    try {
      resultType = BiometryResultType.valueOf(resultTypeName);
    } catch (IllegalArgumentException e) {
      call.reject(
        "Invalid data in the result of the activity",
        INVALID_CONTEXT_ERROR
      );
      return;
    }

    int errorCode = data.getIntExtra(
      prefix + RESULT_ERROR_CODE,
      0
    );
    String errorMessage = data.getStringExtra(
      prefix + RESULT_ERROR_MESSAGE
    );

    switch (resultType) {
      case SUCCESS -> call.resolve();
      // The user cancelled, the system cancelled, or some error occurred.
      // If the user cancelled, errorMessage is the text of the "negative" button,
      // which is not especially descriptive.
      case ERROR -> {
        if (errorCode == BiometricPrompt.ERROR_NEGATIVE_BUTTON) {
          errorMessage = "Cancel button was pressed";
        }

        String mappedCode = biometryErrorCodeMap.get(errorCode);

        if (mappedCode == null) {
          mappedCode = "systemCancel";
        }

        call.reject(errorMessage, mappedCode);
      }
    }
  }

  enum BiometryType {
    NONE(0),
    FINGERPRINT(3),
    FACE(4),
    IRIS(5);

    private final int type;

    BiometryType(int type) {
      this.type = type;
    }

    public int getType() {
      return this.type;
    }
  }
}
