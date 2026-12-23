import { BiometricAuthBase } from './base.js'
import { getBiometryName } from './biometry-names.js'
import type { AuthenticateOptions, CheckBiometryResult } from './definitions.js'
import {
  BiometryError,
  BiometryErrorType,
  BiometryType,
} from './definitions.js'

/* eslint-disable @typescript-eslint/require-await */

export class BiometricAuthWeb extends BiometricAuthBase {
  private biometryType = BiometryType.none
  private biometryTypes: BiometryType[] = []
  private biometryIsEnrolled = false
  private deviceIsSecure = false

  private hasStrongBiometry(): boolean {
    return this.biometryTypes.some(
      (type) =>
        type === BiometryType.faceId ||
        type === BiometryType.touchId ||
        type === BiometryType.fingerprintAuthentication,
    )
  }

  // On the web, return the fake biometry set by setBiometryType().
  override async checkBiometry(): Promise<CheckBiometryResult> {
    const hasBiometry = this.biometryType !== BiometryType.none
    const isAvailable = hasBiometry && this.biometryIsEnrolled
    let reason = ''
    let code = BiometryErrorType.none

    if (!hasBiometry) {
      reason = 'No biometry is available'
      code = BiometryErrorType.biometryNotAvailable
    } else if (!this.biometryIsEnrolled) {
      reason = 'Biometry is not enrolled'
      code = BiometryErrorType.biometryNotEnrolled
    }

    return {
      isAvailable,
      strongBiometryIsAvailable:
        this.biometryIsEnrolled && this.hasStrongBiometry(),
      biometryType: this.biometryType,
      biometryTypes: this.biometryTypes,
      deviceIsSecure: this.deviceIsSecure,
      reason,
      code,
    }
  }

  // On the web, fake authentication with a confirm dialog.
  override async internalAuthenticate(
    options?: AuthenticateOptions,
  ): Promise<void> {
    const result = await this.checkBiometry()

    // First try biometry if available.
    if (
      result.isAvailable &&
      // oxlint-disable-next-line no-alert
      confirm(
        // eslint-disable-next-line @typescript-eslint/prefer-nullish-coalescing -- we want to use the default value if options?.reason is an empty string
        options?.reason ||
          `Authenticate with ${result.biometryTypes
            .map((type) => getBiometryName(type))
            .join(' or ')}?`,
      )
    ) {
      return
    }

    if (options?.allowDeviceCredential) {
      // Either biometry is not available, or the user declined to use it
      // and device security is allowed.
      if (result.deviceIsSecure) {
        // oxlint-disable-next-line no-alert
        if (confirm('Authenticate with device security?')) {
          return
        }

        throw new BiometryError('User cancelled', BiometryErrorType.userCancel)
      }

      if (result.isAvailable) {
        throw new BiometryError(
          'Device is not secure',
          BiometryErrorType.noDeviceCredential,
        )
      }
    } else if (!result.isAvailable) {
      // Biometry is not available and device security is not allowed.
      throw result.biometryType === BiometryType.none
        ? new BiometryError(
            'Biometry is not available',
            BiometryErrorType.biometryNotAvailable,
          )
        : new BiometryError(
            'Biometry is not enrolled',
            BiometryErrorType.biometryNotEnrolled,
          )
    }

    // The user declined to use biometry and device credentials not allowed.
    throw new BiometryError('User cancelled', BiometryErrorType.userCancel)
  }

  // Web only, used for simulating biometric authentication.
  override async setBiometryType(
    type: BiometryType | string | (BiometryType | string)[] | undefined,
  ): Promise<void> {
    if (type === undefined) {
      return
    }

    const requested = Array.isArray(type) ? type : [type]
    const types = requested
      .map((value) => toBiometryType(value))
      .filter((value) => value !== undefined)

    // Only an empty array clears the biometry, not one of invalid values.
    if (types.length === 0 && requested.length > 0) {
      return
    }

    this.biometryType = types[0] ?? BiometryType.none
    this.biometryTypes = this.biometryType === BiometryType.none ? [] : types
  }

  // Web only, used for simulating device unlock security.
  override async setBiometryIsEnrolled(isEnrolled: boolean): Promise<void> {
    this.biometryIsEnrolled = isEnrolled
  }

  // Web only, used for simulating device unlock security.
  override async setDeviceIsSecure(isSecure: boolean): Promise<void> {
    this.deviceIsSecure = isSecure
  }
}

// A numeric enum object also maps each number back to its name.
function toBiometryType(
  value: BiometryType | string,
): BiometryType | undefined {
  return Object.values(BiometryType)
    .filter((type) => typeof type === 'number')
    .find((type) => type === value || BiometryType[type] === value)
}

/* eslint-enable @typescript-eslint/require-await */
