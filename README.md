# Caller ID Android App

This is a production-ready Android application that identifies incoming callers via a remote API.

## Features
- Background call listening using `BroadcastReceiver`.
- Foreground service to ensure the app stays alive.
- HTTP POST request to fetch caller details.
- High-priority notifications with caller names.
- Android 14+ compatibility.

## How to Build
1. Open the project in **Android Studio**.
2. Sync Project with Gradle Files.
3. Build the APK: `Build > Build Bundle(s) / APK(s) > Build APK(s)`.
4. Alternatively, use terminal: `./gradlew assembleDebug`.

## How to Test
1. **Install** the APK on a physical Android device.
2. **Open the app** and click "Start Service".
3. **Grant Permissions**: The app will request `READ_PHONE_STATE`, `READ_CALL_LOG`, and `POST_NOTIFICATIONS`. Ensure all are granted.
4. **Battery Optimization**: On some devices (e.g., Xiaomi, Samsung), you may need to disable battery optimization for this app to ensure the background service isn't killed.
5. **Call the device**: Use another phone to call the test device.
6. **Verify**: A notification should appear with the caller's name (if found in the API).

## Technical Details
- **Language**: Kotlin
- **Networking**: OkHttp
- **JSON Parsing**: Gson
- **Service**: Foreground Service with `specialUse` type for Android 14.
- **Permissions**:
    - `INTERNET`
    - `READ_PHONE_STATE`
    - `READ_CALL_LOG`
    - `FOREGROUND_SERVICE`
    - `FOREGROUND_SERVICE_SPECIAL_USE`
    - `POST_NOTIFICATIONS`
