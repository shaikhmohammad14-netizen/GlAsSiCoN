# Release Signing Configuration

GlAsSiCoN **never commits keystores, aliases, or passwords** into Git. Release signing reads credentials strictly from untracked `local.properties` or CI environment variables:

| Key | Purpose |
| --- | --- |
| `GLASSICON_KEYSTORE_FILE` | Path to `.jks`/`.keystore` relative to project root |
| `GLASSICON_KEYSTORE_PASSWORD` | Keystore password |
| `GLASSICON_KEY_ALIAS` | Key alias inside the keystore |
| `GLASSICON_KEY_PASSWORD` | Key password |

## 1. Generate a Release Keystore (one-time)
```bash
keytool -genkeypair -v \
  -keystore glassicon-release.jks \
  -keyalg RSA -keysize 2048 -validity 10000 \
  -alias glassicon
```

## 2. Local Release Build
Add these lines to your **untracked** `local.properties`:
```properties
GLASSICON_KEYSTORE_FILE=glassicon-release.jks
GLASSICON_KEYSTORE_PASSWORD=YOUR_STORE_PASSWORD
GLASSICON_KEY_ALIAS=glassicon
GLASSICON_KEY_PASSWORD=YOUR_KEY_PASSWORD
```
Then run:
```bash
./gradlew assembleRelease
```
Output APK: `app/build/outputs/apk/release/app-release.apk`

## 3. GitHub Actions CI Release Signing
Add these repository secrets under **Settings → Secrets and variables → Actions**:
- `GLASSICON_KEYSTORE_BASE64` (`base64 -w 0 glassicon-release.jks`)
- `GLASSICON_KEYSTORE_PASSWORD`
- `GLASSICON_KEY_ALIAS`
- `GLASSICON_KEY_PASSWORD`

`.github/workflows/build.yml` automatically decodes, signs, builds, and cleans up the temporary keystore file.
