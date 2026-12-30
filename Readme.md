# Brain Buddy

Brain Buddy is a Java Android app for students to find study partners, organize groups and sessions, share resources, and discuss course topics. A standalone browser preview is included.

## Features

- Animated splash screen, local demo sign-in/sign-up, and guest access.
- Dashboard, student discovery with search and match scores, and study groups.
- Create sessions, browse or add academic resources, and post discussions with replies.
- Edit the student profile, view notifications, and mark them as read.
- SC&D Lab demos for threads, producer-consumer, and safe lock handling.

## Run the Android app

Requirements: Android Studio, Java 17, Android SDK Platform 35, and an Android 7.0/API 24+ emulator or device.

1. Open this folder in Android Studio and let Gradle sync.
2. Install SDK Platform 35 if prompted.
3. Start an emulator or connect a device, select the `app` configuration, and press **Run**.

Build a debug APK from PowerShell:

```powershell
.\gradlew.bat :app:assembleDebug
```

APK output: `app\build\outputs\apk\debug\app-debug.apk`.

## Run the browser preview

Open `preview.html` in a desktop browser. On Windows PowerShell:

```powershell
Start-Process .\preview.html
```

No Node.js, npm, or development server is required.

## Sign-in and profile flow

Sign in or create a local demo account, or continue as guest. After sign-in/sign-up, the dashboard opens first; incomplete profiles then see a prompt. **Complete profile** opens a blank form, while **Skip for now** leaves it incomplete and the prompt returns on a later sign-in. Guest mode skips the prompt and displays **Guest** without changing the saved student profile.

Authentication is only simulated: email addresses are not verified and passwords are never saved.

## Data and limitations

- Android data is stored locally in SQLite. Browser-preview data uses browser storage and is separate from Android data.
- There is no backend, cloud sync, or cross-device synchronization. Clearing app storage resets Android demo data; clearing browser storage resets the preview.
- Sample academic resources link to their publishers; opening those links may require internet access.

## Tests

With the Android SDK configured, run the local unit tests from PowerShell:

```powershell
.\gradlew.bat :app:testDebugUnitTest
```

Tests are in `app\src\test\java\com\brainbuddy\app`.

## SC&D lab reference

See [LAB_IMPLEMENTATION.md](LAB_IMPLEMENTATION.md) for the lab-topic-to-source map.
