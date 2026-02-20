import SwiftUI
import ComposeApp

@main
struct iOSApp: App {

    init(){
        doInitKoin()
    }
    var body: some Scene {
        WindowGroup {
            ContentView()
        }
    }
}