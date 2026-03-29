# Android Broadcast City Explorer

Two companion Android apps demonstrating custom-permission broadcast communication, dynamic fragment layouts, and ViewModel-driven state management.

## Apps

### [BroadcastSender](BroadcastSender/)
Sends permission-protected broadcasts. Two buttons — **Attractions** and **Restaurants** — each fire a distinct action that CityExplorer listens for.

### [CityExplorer](CityExplorer/)
Receives the broadcasts and opens the corresponding screen. Each screen shows a selectable list of Chicago destinations; tapping one loads its website in an embedded WebView. Layout adapts dynamically between portrait (full-screen list → full-screen detail) and landscape (1:2 side-by-side split).

## How to run

1. Open both projects in Android Studio (File → Open each folder separately).
2. Install **CityExplorer** first so its receivers are registered before any broadcasts arrive.
3. Install and launch **BroadcastSender**, grant the permission prompt, then tap either button.

## Tech stack

- Java
- AndroidX Fragment, Lifecycle ViewModel/LiveData, AppCompat
- Material Components, ConstraintLayout
- Custom broadcast permission (`protectionLevel="dangerous"`)
- WebView inline browsing
- Dynamic `FragmentTransaction` with back-stack management

## Requirements

- Android 7.0+ (API 24)
- Both apps must be installed on the same device/emulator
