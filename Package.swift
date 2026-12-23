// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "AparajitaCapacitorBiometricAuth",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "AparajitaCapacitorBiometricAuth",
            targets: ["AparajitaCapacitorBiometricAuth"])
    ],
    dependencies: [
        .package(name: "capacitor-ios", path: "demo/ios/App/CapApp-SPM/symlinks/capacitor-ios")
    ],
    targets: [
        .target(
            name: "AparajitaCapacitorBiometricAuth",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor-ios")
            ],
            path: "ios/Sources/BiometricAuthNative")
    ]
)
