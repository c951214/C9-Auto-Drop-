# C9 Auto Drop

Android Studio / GitHub Actions starter project for the C9 Auto Drop floating panel.

## Included
- Dark floating panel branded C9 Auto Drop
- Auto Nums, Auto Alpha, Auto Words, iPhone drop, Speed Based switches
- Set send position helper button
- Hide and Close controls
- Uses the phone's existing keyboard; does not install or replace a keyboard
- Prepare/copy up to 10 comma- or line-separated entries for manual paste
- GitHub Actions workflow builds a debug APK on push or manual workflow dispatch

## Build on GitHub
1. Create a GitHub repository.
2. Extract this ZIP and upload the **contents** of this folder to the repository root (not the ZIP itself).
3. Open the repository's **Actions** tab.
4. Select **Build Android APK** and run it, or push a commit.
5. Open the completed workflow run and download the `C9-Auto-Drop-debug` artifact.

## Build locally
Requires JDK 17 and Gradle 8.9:
`gradle assembleDebug`

## Important limitations
Android does not allow an ordinary app to silently type into and press Send in another app. This project deliberately prepares and copies up to 10 entries; the user pastes them into the intended chat and presses Send. It does not automate repeated messages, bypass app protections, or send messages without user action. The floating panel requires the Android "Display over other apps" permission.

The supplied TikTok URL was partially masked (`@........error..1`), so it is not embedded as a clickable profile URL. The YouTube channel and WhatsApp number are displayed in the launcher screen. A profile photo from the user's prior uploads is included as a placeholder asset only if added manually later; replace `app/src/main/res/drawable/profile_placeholder.png` with a square image if desired.
