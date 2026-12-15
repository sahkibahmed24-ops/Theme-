# Releasing to Google Play (when you are ready)

The CI builds a **debug** APK, which is fine for testing but not for the Play Store.

1. Create a keystore (keep it OUT of git and back it up!):
   ```bash
   keytool -genkey -v -keystore release.jks -keyalg RSA -keysize 2048 -validity 10000 -alias theme
   ```
2. Base64-encode it and store it as a GitHub secret (`Settings → Secrets and variables → Actions`):
   `KEYSTORE_BASE64`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`.
3. Add a `signingConfigs.release` block in `app/build.gradle.kts` reading from environment variables, and attach it to `buildTypes.release`.
4. In the workflow, decode the secret to a file and run `./gradlew bundleRelease` to get an `.aab` for Play Console.
5. Bump `versionCode` / `versionName` in `app/build.gradle.kts` for every release.
