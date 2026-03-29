# Broadcast Sender

An Android app that sends custom-permission-protected broadcasts to the companion [CityExplorer](../CityExplorer) app. Tapping either button fires a broadcast that triggers the CityExplorer to open the corresponding screen.

## Screenshot

![App screenshot](screenshots/screenshot.png)

## How it works

- Declares a custom `dangerous` permission: `com.example.broadcastsender.RECEIVE_EVENTS`
- On first launch requests this permission at runtime (API 29+ behavior for app-defined permissions)
- **Attractions** button → broadcasts `ACTION_ATTRACTIONS`
- **Restaurants** button → broadcasts `ACTION_RESTAURANTS`
- CityExplorer must be installed and running to receive the broadcasts

## Tech stack

- Java
- AndroidX AppCompat, ConstraintLayout
- Custom broadcast permission with `protectionLevel="dangerous"`
- Runtime permission request with pending-intent retry

## Requirements

- Android 7.0+ (API 24)
- CityExplorer companion app installed

## Build

Open in Android Studio Ladybug or later and sync Gradle.

```
compileSdk  35
minSdk      24
targetSdk   35
AGP         9.1.0
Gradle      9.3.1
```
