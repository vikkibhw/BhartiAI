# Bharti AI (starter Android app)

This is a free, code-based Android starter app for Bharti AI. Version 1 includes Hindi speech input (using Android's speech recognition service), text-to-speech, time/date answers, and launching a few installed apps.

## Build APK without installing Android Studio on the school computer

1. Open the repository's **Actions** tab.
2. Select **Build Bharti AI APK** and press **Run workflow**.
3. Wait for the workflow to finish successfully. Open the completed run and download the `BhartiAI-debug-apk` artifact.
4. Extract the downloaded ZIP; it contains `app-debug.apk`.
5. Transfer `app-debug.apk` to your Android phone and install it. If Android asks, allow installation from that source.

## Current commands
- time batao / समय बताओ
- aaj ki date batao / आज की तारीख बताओ
- WhatsApp kholo
- YouTube kholo
- Chrome kholo
- Settings kholo
- Calculator kholo
- help

## Important
- This first version is a command-based assistant, not yet a full generative AI. No paid API key is used.
- Speech recognition availability and Hindi voice depend on the phone's installed speech services and internet/device settings.
- App launching is limited to apps installed on the device and Android's rules.
- Never add bank passwords, OTPs, UPI PINs, or other secrets to the app or repository.