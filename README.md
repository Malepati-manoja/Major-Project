# Namma Kelsa

Namma Kelsa is a Kotlin Android Studio project for a local daily-wage worker marketplace. It follows the supplied project brief with worker profile creation, availability, gallery upload placeholders, customer search, filtering, saved workers, worker details, and direct call actions.

## Open in Android Studio

1. Open this folder: `C:\Users\Madhuri\Desktop\Empty File`
2. Let Android Studio sync Gradle.
3. Run the `app` configuration on an emulator or phone.

## Firebase setup

The code includes Firebase Auth, Firestore, and Storage dependencies plus a `FirebaseRepository`. To connect a real Firebase project:

1. Add your Android app in Firebase Console with package `com.example.nammakelsa`.
2. Download `google-services.json`.
3. Place it in `app/google-services.json`.
4. Add `id "com.google.gms.google-services"` back to the `plugins` block in `app/build.gradle`.
5. Replace the demo OTP/gallery placeholders with Firebase Phone Auth and Storage picker upload logic.

The app currently uses demo workers when Firebase is not configured, so it can run for presentation and UI review immediately.
