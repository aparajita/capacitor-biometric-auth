import Capacitor
import SwiftUI

public struct CapacitorView: UIViewControllerRepresentable {
  public func makeUIViewController(context _: Context) -> CAPBridgeViewController {
    CAPBridgeViewController()
  }

  public func updateUIViewController(_: CAPBridgeViewController, context _: Context) {}
}
