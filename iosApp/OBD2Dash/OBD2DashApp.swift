import Shared
import SwiftUI

@main
struct OBD2DashApp: App {
    var body: some Scene {
        WindowGroup {
            ContentView()
        }
    }
}

/// Build pipeline check: if this screen shows the shared greeting, the Kotlin
/// framework was compiled, linked and called from Swift on a real iPhone.
struct ContentView: View {
    var body: some View {
        VStack(spacing: 12) {
            Text("OBD2 Dash")
                .font(.largeTitle.bold())
            Text(SharedInfo.shared.greeting())
                .multilineTextAlignment(.center)
            Text("Pipeline check. The dashboard comes next.")
                .font(.footnote)
                .foregroundStyle(.secondary)
        }
        .padding()
    }
}
