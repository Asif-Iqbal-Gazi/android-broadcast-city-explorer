# City Explorer

An Android app that receives custom broadcasts from the companion [BroadcastSender](../BroadcastSender) app and displays lists of Chicago attractions and restaurants, each with an embedded web view of the destination's website.

## Screenshot

![App screenshot](screenshots/screenshot.png)

## Features

- **BroadcastReceiver** listening for custom-permission-gated intents
- **Dynamic fragment layout** — portrait shows list then detail; landscape splits 1:2
- **ViewModel + LiveData** for selection state across configuration changes
- **WebView** renders each destination's website inline
- Two sections: Attractions (museums, parks, landmarks) and Restaurants

## How it works

1. Launch CityExplorer — it registers receivers and requests the broadcast permission
2. Launch BroadcastSender and tap **Attractions** or **Restaurants**
3. CityExplorer receives the broadcast and opens the corresponding screen
4. Tap any item in the list to load its website in the right-hand panel

## Tech stack

- Java
- AndroidX Fragment, Lifecycle ViewModel/LiveData, AppCompat
- Material Components
- Custom broadcast permission (`com.example.broadcastsender.RECEIVE_EVENTS`)
- WebView with inline browsing

## Requirements

- Android 7.0+ (API 24)
- BroadcastSender companion app installed

## Build

Open in Android Studio Ladybug or later and sync Gradle.

```
compileSdk  35
minSdk      24
targetSdk   35
AGP         9.1.0
Gradle      9.3.1
```
