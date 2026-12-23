package com.aparajita.capacitor.biometricauth;

public enum BiometryStrength {
  WEAK(0),
  STRONG(1);

  private final int value;

  BiometryStrength(int value) {
    this.value = value;
  }

  public int getValue() {
    return value;
  }
}
