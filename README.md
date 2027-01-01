# DiditSDK for Flutter

A Flutter plugin for Didit Identity Verification. Wraps the native iOS and Android SDKs with a unified Dart API for document scanning, NFC passport reading, face verification, and liveness detection.

## Requirements

| Requirement | Minimum Version |
|-------------|----------------|
| Flutter | 3.41+ |
| Dart | 3.11+ |
| iOS | 13.0+ (`all`/`nfc` variants require 15.0+) |
| Android | API 23+ (6.0 Marshmallow) |
| Android build toolchain | Kotlin 2.1.10+, Android Gradle Plugin 8.6.0+, Gradle 8.7+, JDK 17 |

## Installation

Add the dependency to your `pubspec.yaml`:

```yaml
dependencies:
  didit_sdk: ^4.19.2
```

Then run:

```bash
flutter pub get
```

### Native SDK Variants

The Flutter plugin can install the same native SDK variants exposed by the iOS and Android SDKs:

| Variant | Automatic capture | NFC passport reading | Flutter package | Use when |
|---------|-------------------|----------------------|-----------------|----------|
| `all` | Yes | Yes | `didit_sdk` | You want the complete SDK (default) |
| `core` | Yes | No | `didit_sdk_core` | You do not need NFC passport reading |
| `autodetection` (deprecated) | Yes | No | `didit_sdk_autodetection` | Nothing: identical to `core`, switch to `didit_sdk_core` |
| `nfc` | Yes | Yes | `didit_sdk_nfc` | You need NFC passport reading |

Since native SDK 4.10.0 automatic capture is in every variant (the Didit tiny detectors replace TensorFlowLite on iOS and MediaPipe on Android), so `autodetection` is deprecated and identical to `core`; the Android `didit-sdk-autodetection-play` artifact is no longer published.

The variant packages expose exactly the same Dart API as `didit_sdk` and pin the matching native SDK variant on BOTH platforms.
Depend on exactly one of them and import from the package you chose (e.g. `package:didit_sdk_core/sdk_flutter.dart`).
On iOS this works under both Swift Package Manager and CocoaPods; on Android the variant package sets the default for `diditSdkAndroidVariant` (still overridable in `gradle.properties`).

### Authentication

Didit Authentication (end-user sign-up and sign-in on the hosted Didit page, passkeys, sessions in the Keychain or Android Keystore, sign-out and step-ups) is a separate package in this repository, with its own version:

| Package | Purpose | Native module | Flutter version |
|---------|---------|---------------|---------|
| `didit_sdk` (and its variants above) | Identity verification | `DiditSDK` / `me.didit:didit-sdk` | 4.19.2 |
| [`didit_auth`](packages/didit_auth) | Authentication | `DiditSDK/Auth` / `me.didit:didit-auth` | 0.1.4 |

Both packages pin Android 4.19.2 and iOS 4.19.2, so you can install them in the same app.

### iOS Setup

The plugin supports both of Flutter's iOS dependency managers: Swift Package Manager and CocoaPods.

#### Swift Package Manager

If your Flutter version has Swift Package Manager support enabled (opt in with `flutter config --enable-swift-package-manager` on Flutter 3.24+), the plugin is consumed as a Swift package automatically.
No Podfile configuration is needed - the native DiditSDK dependency resolves from GitHub on its own.

By default the full native SDK is installed (the `all` variant, including NFC), which requires an iOS 15.0+ deployment target.
Set your app's iOS deployment target accordingly in Xcode (Runner target and project).

Location verification with Swift Package Manager is not available through this plugin yet, because Flutter's Swift package manifests cannot read a Podfile flag to pick the native Location product.
Use CocoaPods with `$DiditSdkIosLocationEnabled` (see [Location Configuration](#location-configuration-for-the-location-verification-step)) for workflows that include a Location step.

To use a smaller native SDK variant, depend on the matching variant package instead of `didit_sdk` (see "Native SDK Variants" above):

```yaml
dependencies:
  didit_sdk_core: ^4.19.2 # or didit_sdk_autodetection / didit_sdk_nfc
```

The `core` and `autodetection` variants allow an iOS 13.0 deployment target; `nfc` requires 15.0+ like the default.

#### CocoaPods

The Flutter plugin picks the native iOS SDK variant from `$DiditSdkIosVariant`, a Ruby global you set in your app's `ios/Podfile`. The plugin's `didit_sdk.podspec` reads the same global, so the choice is consistent and — critically — it survives every implicit `pod install` that `flutter build` triggers. Configure your `ios/Podfile` like this:

```ruby
# Pick one: 'all', 'core', 'autodetection' (deprecated, same as 'core'), 'nfc'
$DiditSdkIosVariant = 'all'
# Optional, default off: set to true to include the Location verification step
# $DiditSdkIosLocationEnabled = true

didit_sdk_ios_deployment_target = ['all', 'nfc'].include?($DiditSdkIosVariant) ? '15.0' : '13.0'
platform :ios, didit_sdk_ios_deployment_target

didit_sdk_ios_pod = case $DiditSdkIosVariant
                    when 'all'
                      'DiditSDK/All'
                    when 'core'
                      'DiditSDK/Core'
                    when 'autodetection' # deprecated, identical to core
                      'DiditSDK/Core'
                    when 'nfc'
                      'DiditSDK/NFC'
                    else
                      raise "Invalid $DiditSdkIosVariant '#{$DiditSdkIosVariant}'. Supported values: all, core, autodetection, nfc."
                    end
didit_sdk_ios_pod += '-Location' if $DiditSdkIosLocationEnabled # only for workflows with a Location step
didit_sdk_ios_podspec = 'https://raw.githubusercontent.com/didit-protocol/sdk-ios/4.19.2/DiditSDK.podspec'

target 'Runner' do
  use_frameworks!

  pod didit_sdk_ios_pod, :podspec => didit_sdk_ios_podspec

  flutter_install_all_ios_pods File.dirname(File.realpath(__FILE__))
end

post_install do |installer|
  installer.pods_project.targets.each do |target|
    flutter_additional_ios_build_settings(target)
    target.build_configurations.each do |config|
      config.build_settings['IPHONEOS_DEPLOYMENT_TARGET'] = didit_sdk_ios_deployment_target
    end
  end
end
```

The default variant is `all`. Variants `all` and `nfc` require an iOS 15.0+ deployment target. Variants `core` and `autodetection` can target iOS 13.0+.

To change variant, edit the `$DiditSdkIosVariant` line, then refresh CocoaPods so the previous variant's binaries are not reused:

```bash
cd ios
rm -rf Pods Podfile.lock
pod install
```

`$DiditSdkIosVariant` is the only mechanism that reliably survives `flutter build` / `flutter run`. The plugin also accepts a `DIDIT_SDK_IOS_VARIANT` environment variable as a CI fallback, but env vars set inline in a shell command (`DIDIT_SDK_IOS_VARIANT=nfc flutter build ...`) are typically lost the next time Flutter spawns CocoaPods. Prefer the Podfile global.

The variant packages (`didit_sdk_core`, `didit_sdk_autodetection`, `didit_sdk_nfc`) pin their native subspec directly and intentionally ignore `$DiditSdkIosVariant`; when building one of them with CocoaPods, keep your Podfile's DiditSDK subspec line and deployment target matched to that variant.

### Android Setup

The Flutter plugin selects the native Android SDK variant from `diditSdkAndroidVariant`. The default variant is `all`. To choose another variant, add this to `android/gradle.properties`:

```properties
diditSdkAndroidVariant=core
```

Supported values are `all`, `core`, `autodetection`, and `nfc`.

If you use `all` or `nfc`, add the following packaging rule to your `android/app/build.gradle.kts` inside the `android` block:

```kotlin
android {
    packaging {
        resources {
            pickFirsts += "META-INF/versions/9/OSGI-INF/MANIFEST.MF"
        }
    }
}
```

This resolves a duplicate metadata file shipped by the SDK's cryptography dependencies (BouncyCastle). Without it the build will fail with a `mergeDebugJavaResource` error. This rule is not needed for `core` or `autodetection`.

## Permissions

### iOS

Add the following keys to your app's `Info.plist`:

| Permission | Info.plist Key | Description | Required |
|------------|----------------|-------------|----------|
| Camera | `NSCameraUsageDescription` | Document scanning and face verification | Yes |
| Microphone | `NSMicrophoneUsageDescription` | Video recording for liveness checks | Yes |
| Photo Library | `NSPhotoLibraryUsageDescription` | Upload documents from device gallery | Yes |
| NFC | `NFCReaderUsageDescription` | Read NFC chips in passports/ID cards | If using NFC |
| Location | `NSLocationWhenInUseUsageDescription` | Location verification step | If your workflows include Location (see [Location Configuration](#location-configuration-for-the-location-verification-step)) |

```xml
<key>NSCameraUsageDescription</key>
<string>Camera access is required for identity verification.</string>
<key>NSMicrophoneUsageDescription</key>
<string>Microphone access is required for liveness verification.</string>
<key>NSPhotoLibraryUsageDescription</key>
<string>Photo library access is required to upload documents.</string>
<key>NFCReaderUsageDescription</key>
<string>NFC is used to read passport chip data for identity verification.</string>
```

If any required iOS privacy key is missing, iOS terminates the app as soon as the SDK tries to access that protected resource. For example, missing `NSCameraUsageDescription` causes a crash when the user taps the document camera's take photo button.

#### NFC Configuration (for passport/ID chip reading)

1. **Add NFC Capability** in Xcode:
   - Select your target > Signing & Capabilities > + Capability > Near Field Communication Tag Reading

2. **Add ISO7816 Identifiers** to `Info.plist`:
   ```xml
   <key>com.apple.developer.nfc.readersession.iso7816.select-identifiers</key>
   <array>
       <string>D23300000045737445494420763335</string>
       <string>A0000002471001</string>
       <string>A0000002472001</string>
       <string>00000000000000</string>
   </array>
   ```

3. **Add an entitlements file** with NFC tag reading enabled:
   ```xml
   <key>com.apple.developer.nfc.readersession.formats</key>
   <array>
       <string>TAG</string>
   </array>
   ```

Make sure the app's provisioning profile includes the NFC Tag Reading capability. If the bundle ID is not configured for NFC in your Apple Developer account, Xcode will fail signing with a missing `com.apple.developer.nfc.readersession.formats` entitlement.

This NFC configuration is not needed when `$DiditSdkIosVariant` is `'core'` or `'autodetection'`.

#### Location Configuration (for the Location verification step)

Only needed when your workflows include a Location step (see [Bank and Location Steps](#bank-and-location-steps)).

1. **Enable it in your Podfile.** The step runs on Core Location, which the native SDK ships as separate `-Location` variants (`DiditSDK/All-Location`, `DiditSDK/Core-Location`, `DiditSDK/NFC-Location`), so apps that never run the step do not link location APIs. Set the opt-in flag before `pod install`; it is off by default:
   ```ruby
   $DiditSdkIosLocationEnabled = true
   ```
   The plugin podspec then depends on the `-Location` twin of your variant (`all` -> `All-Location`, `core` and `autodetection` -> `Core-Location`, `nfc` -> `NFC-Location`), and your Podfile must declare that same single subspec, as in the Podfile above (`didit_sdk_ios_pod += '-Location' if $DiditSdkIosLocationEnabled`). Declare exactly one DiditSDK subspec: two would vendor two copies of the framework. The `DIDIT_SDK_IOS_LOCATION_ENABLED=true` environment variable is a CI fallback.
   Swift Package Manager cannot select the Location product through this plugin yet, so use CocoaPods for Location.
   Without it the step reports that the device cannot place the person.

2. **Usage strings** in `Info.plist`. `NSLocationTemporaryUsageDescriptionDictionary` is optional: with it, a step that needs a precise position can ask once for precise location when the person granted only an approximate one (iOS 14+). Its purpose key must be exactly `DiditLocationVerification`.
   ```xml
   <key>NSLocationWhenInUseUsageDescription</key>
   <string>Your location is used to confirm where you are for this verification.</string>
   <key>NSLocationTemporaryUsageDescriptionDictionary</key>
   <dict>
       <key>DiditLocationVerification</key>
       <string>This verification needs your precise location once.</string>
   </dict>
   ```
   Translate both in your `InfoPlist.strings` files (iOS looks the precise-location string up by its purpose key), for example `es.lproj/InfoPlist.strings`:
   ```
   "NSLocationWhenInUseUsageDescription" = "Tu ubicación se usa para confirmar dónde estás en esta verificación.";
   "DiditLocationVerification" = "Esta verificación necesita tu ubicación precisa una vez.";
   ```

3. **App Store privacy label.** Declare Precise Location and Coarse Location (iOS shares the coarse one when the person turns precise location off) for App Functionality, linked to the user and not used for tracking.

### Android

The following permissions are declared in the native SDK's `AndroidManifest.xml` and merged automatically:

| Permission | Description | Required |
|------------|-------------|----------|
| `INTERNET` | Network access for API communication | Yes |
| `ACCESS_NETWORK_STATE` | Detect network availability | Yes |
| `CAMERA` | Document scanning and face verification | Yes |
| `NFC` | Read NFC chips in passports/ID cards | If using NFC |
| `ACCESS_FINE_LOCATION` | Precise position for the Location verification step | Declared by `didit-sdk-core` and merged into your app |
| `ACCESS_COARSE_LOCATION` | Approximate position for the Location verification step | Declared by `didit-sdk-core` and merged into your app |

Camera and NFC hardware features are declared as optional (`android:required="false"`), so your app can be installed on devices without these features. When `diditSdkAndroidNfcEnabled=false`, the Android NFC permission and feature are not added by the SDK.

The location hardware features (`android.hardware.location`, `android.hardware.location.gps` and `android.hardware.location.network`) are optional too, and on Android 12+ the person can grant precise or approximate location. If your merged manifest has these permissions, declare Approximate location and Precise location as collected data in your app's Google Play Data safety form. If your app never runs Location verification, remove them from your merged manifest (`xmlns:tools="http://schemas.android.com/tools"` on the `<manifest>` element):

```xml
<uses-permission android:name="android.permission.ACCESS_FINE_LOCATION" tools:node="remove" />
<uses-permission android:name="android.permission.ACCESS_COARSE_LOCATION" tools:node="remove" />
```

#### Runtime Permissions

The SDK handles Android runtime permission requests automatically. When the user reaches a step that requires camera access:

1. The SDK prompts for camera permission if not already granted
2. If the user **denies** the permission, an error message is displayed with a "Try Again" button
3. If the user **grants** the permission, the verification flow continues

You do not need to request camera permission in your app code before calling `startVerification()` — the SDK manages this internally.

## Quick Start

```dart
import 'package:didit_sdk/sdk_flutter.dart';

final result = await DiditSdk.startVerification('your-session-token');

switch (result) {
  case VerificationCompleted(:final session):
    print('Status: ${session.status}');
    print('Session ID: ${session.sessionId}');
  case VerificationCancelled():
    print('User cancelled');
  case VerificationFailed(:final error):
    print('Error: ${error.type} - ${error.message}');
}
```

## Integration Methods

The SDK supports two integration methods:

### Method 1: API Integration (Recommended for Production)

Your backend creates a session via the Didit API and returns the session token. This gives you full control over session creation, user tracking, and security.

Read more about how the create session API works here:
https://docs.didit.me/reference/create-session-verification-sessions

```dart
// Your backend creates a session and returns the token
final sessionToken = await yourBackend.createVerificationSession(userId);

// Pass the token to the SDK
final result = await DiditSdk.startVerification(sessionToken);
```

This approach gives you full control over:

- Associating sessions with your users (`vendor_data`)
- Setting contact details, expected details, and metadata
- Configuring callbacks per session

### Method 2: Unilink Integration (Simpler)

For simpler integrations, the SDK can create sessions directly using your workflow ID — no backend needed:

```dart
final result = await DiditSdk.startVerificationWithWorkflow(
  'your-workflow-id',
  vendorData: 'user-123',
  config: DiditConfig(loggingEnabled: true),
);
```

> **Note:** Advanced session parameters (`contact_details`, `expected_details`, `metadata`) are only available through the API Integration method, where your backend calls the [Create Session API](https://docs.didit.me/sessions-api/create-session) directly.

## Configuration

Customize the SDK behavior by passing a `DiditConfig` object:

```dart
final result = await DiditSdk.startVerification(
  'your-session-token',
  config: DiditConfig(
    languageCode: 'he',       // Force Hebrew language
    showLanguageSelector: true, // Let the user change language
    fontFamily: 'Avenir',     // Custom font
    loggingEnabled: true,     // Debug logging
  ),
);
```

### Configuration Options

| Option | Type | Default | Description |
|--------|------|---------|-------------|
| `languageCode` | `String?` | Device locale | Supported SDK language code (e.g. `"en"`, `"he"`, `"pt-BR"`) |
| `showLanguageSelector` | `bool` | `false` | Show the web-style language selector on the welcome screen |
| `fontFamily` | `String?` | System font | Custom font family name |
| `loggingEnabled` | `bool` | `false` | Enable SDK debug logging |
| `showCloseButton` | `bool` | `true` | Show the close (X) button on verification step screens |
| `showExitConfirmation` | `bool` | `true` | Show a confirmation dialog when the user attempts to exit |
| `closeOnComplete` | `bool` | `false` | Auto-dismiss the verification UI when complete |
| `defaultDocumentCamera` | `CameraLens?` | Native default (`back`) | Lens used when first entering the document capture screen |
| `defaultLivenessCamera` | `CameraLens?` | Native default (`front`) | Lens used when first entering the liveness (passive face) capture screen |
| `showDocumentCameraSwitchButton` | `bool` | `true` | Show the in-capture camera switcher on the document screen |
| `showLivenessCameraSwitchButton` | `bool` | `true` | Show the in-capture camera switcher on the liveness screen |

All fields are optional. If no config is provided, the SDK uses sensible defaults matching the native iOS and Android SDKs.

### `languageCode`

Sets the language for the entire verification UI. Pass a supported SDK language code such as `en`, `he`, `pt-BR`, `zh-CN`, or `zh-TW`. Codes are case-insensitive, and underscores can replace hyphens, so `EN`, `pt_BR`, `zh-cn`, and `ZH_TW` also work. Hebrew accepts `he` and `iw`. Montenegrin accepts `cnr` and `sr-ME`.

An empty or unsupported code such as `en-US` or `zh-Hans` leaves language selection to the native SDK. If you omit the option, Flutter forwards the device locale. The native SDK falls back to English when the device language is unsupported.

```dart
// Force Hebrew
await DiditSdk.startVerification(token, config: DiditConfig(languageCode: 'he'));

// Use device locale (default)
await DiditSdk.startVerification(token);
```

#### Android locale filters

Keep using `he` and `id` in Dart. If your app packages all languages, leave it unfiltered. If it filters languages, Android needs `iw` alongside `he` and `in` alongside `id`. Otherwise the verification text can fall back to English even when the layout is right to left.

All Flutter variants are Android libraries. The app can finalize its filters before the library is configured, so the plugin leaves them alone. In `android/app/build.gradle.kts`, extend your existing filter after selecting the languages (Android Gradle Plugin 8.8+):

```kotlin
android {
    androidResources {
        if ("he" in localeFilters) localeFilters.add("iw")
        if ("id" in localeFilters) localeFilters.add("in")
    }
}
```

If you use `resourceConfigurations` or `resConfigs`, add the matching pairs directly to that list in the same default config or flavor. For example, change `resConfigs "en", "he"` to `resConfigs "en", "he", "iw"`. For generated builds, edit the source of the filter and check the final APK in APK Analyzer.

Android SDK 4.19.0 includes Hebrew `values-iw` but lacks Indonesian `values-in`. Keeping `in` only helps once the native dependency ships those resources. On this version, pass `he` for Hebrew. Explicit `he-IL` requires a newer native SDK.

### `showLanguageSelector`

Set this to `true` to let users change the verification language from the welcome screen. The selector is hidden by default.

```dart
await DiditSdk.startVerification(
  token,
  config: const DiditConfig(showLanguageSelector: true),
);
```

### `fontFamily`

Overrides the font used throughout the SDK UI. The font must be registered in your app's native configuration:

- **iOS:** Add the font file to your Xcode project and list it in `Info.plist` under `UIAppFonts`.
- **Android:** Place the font file in `android/app/src/main/res/font/`.

```dart
await DiditSdk.startVerification(token, config: DiditConfig(fontFamily: 'Avenir'));
```

### `loggingEnabled`

Enables verbose debug logging from the native SDK. Useful during development to inspect the SDK's internal state, API calls, and error details. Should be disabled in production.

```dart
await DiditSdk.startVerification(token, config: DiditConfig(loggingEnabled: true));
```

### Language Support

The SDK supports **54 languages**. If no language is specified, the SDK uses the device locale with English as fallback.

#### Supported Languages

| Language | Code | Language | Code |
|----------|------|----------|------|
| Albanian | `sq` | Kazakh | `kk` |
| Arabic | `ar` | Korean | `ko` |
| Armenian | `hy` | Kyrgyz | `ky` |
| Bengali | `bn` | Latvian | `lv` |
| Bosnian | `bs` | Lithuanian | `lt` |
| Bulgarian | `bg` | Macedonian | `mk` |
| Catalan | `ca` | Malay | `ms` |
| Chinese | `zh` | Mongolian | `mn` |
| Chinese (Simplified) | `zh-CN` | Montenegrin | `cnr` |
| Chinese (Traditional) | `zh-TW` | Norwegian | `no` |
| Croatian | `hr` | Persian | `fa` |
| Czech | `cs` | Polish | `pl` |
| Danish | `da` | Portuguese | `pt` |
| Dutch | `nl` | Portuguese (Brazil) | `pt-BR` |
| English | `en` | Romanian | `ro` |
| Estonian | `et` | Russian | `ru` |
| Finnish | `fi` | Serbian | `sr` |
| French | `fr` | Slovak | `sk` |
| Georgian | `ka` | Slovenian | `sl` |
| German | `de` | Somali | `so` |
| Greek | `el` | Spanish | `es` |
| Hebrew | `he` | Swedish | `sv` |
| Hindi | `hi` | Thai | `th` |
| Hungarian | `hu` | Turkish | `tr` |
| Indonesian ([Android limitation](#android-locale-filters)) | `id` | Ukrainian | `uk` |
| Italian | `it` | Uzbek | `uz` |
| Japanese | `ja` | Vietnamese | `vi` |

### Camera Settings

Control which camera lens opens by default on the document and liveness capture screens, and whether the in-capture camera switcher is shown to the user.

```dart
final result = await DiditSdk.startVerification(
  'your-session-token',
  config: DiditConfig(
    defaultDocumentCamera: CameraLens.back,        // back is the default
    defaultLivenessCamera: CameraLens.front,       // front is the default
    showDocumentCameraSwitchButton: true,          // false to lock to the chosen lens
    showLivenessCameraSwitchButton: true,
  ),
);
```

If the requested lens isn't present on the device (for example a tablet with no front camera), the native SDK transparently falls back to the first available camera so capture still works. The in-capture camera switcher is also hidden automatically on devices that expose only one camera, regardless of the `show…SwitchButton` flag.

## Advanced Session Parameters

Parameters like `contact_details`, `expected_details`, and `metadata` are only supported through the **API Integration** method. Your backend creates the session with full parameter support, then passes the `session_token` to the SDK.

Read more about how the create session API works here:
https://docs.didit.me/reference/create-session-verification-sessions

```dart
// Your backend handles the full session creation:
// POST /v3/session/ with contact_details, expected_details, metadata, etc.
final sessionToken = await yourBackend.createSession(userId);

// The SDK only needs the token
final result = await DiditSdk.startVerification(sessionToken);
```

## Bank and Location Steps

Workflows can include a Bank verification step and a Location verification step. The native SDKs draw both screens, so there is no Dart API to call: start the verification as usual and handle the same [`VerificationResult`](#verification-results), in the language set by [`languageCode`](#languagecode).

> **Availability:** these steps ship with native SDK 4.14.5, which this release pins. They run inside the existing start-verification call: there is no new Dart API.

- **Location:** the SDK explains why it needs the position, asks for location permission, reads the position once while the step is on screen and never tracks it in the background. On iOS it needs the opt-in `$DiditSdkIosLocationEnabled` flag and usage strings from [Location Configuration](#location-configuration-for-the-location-verification-step); on Android `didit-sdk-core` declares the location permissions and they are merged into your app (see [Android](#android); remove them with `tools:node="remove"` if you never run the step). Without the iOS flag or usage string, or with the Android permissions removed, the step shows no prompt: it reports that the device cannot place the person and the workflow's own settings decide what happens next.
- **Bank:** the person picks their bank and the SDK opens the bank's page (or a page Didit hosts) in the system browser, then returns to the SDK, which reads the outcome from Didit. Your app needs no setup, permission, URL scheme or intent filter for it.

## Bank Link

Bank Link connects a bank account once, verifies who owns it, and keeps reading balances and transactions for as long as the person allows. Every screen, string and the 54 languages are the native SDKs': this wrapper opens the flow, hands it the configuration and reports the events and the result. It adds no copy of its own.

The token is the link's `client_token` (`blt_...`), minted by your backend with `POST /v3/bank/links/`. **The API key stays on your server**: the app only ever receives that client token.

> **Availability:** Bank Link is a preview in the native SDKs and is not switched on in this release yet. Until a release switches it on, `presentBankLink` settles as a `failed` exit, `resumeBankLink` returns `null` and `handleBankLinkReturn` answers `false` for every address; the Dart API below is the same one you will call then. Nothing else of the SDK changes, so wiring the calls now is safe.

```dart
final result = await DiditSdk.presentBankLink(
  clientToken, // blt_...
  options: const BankLinkOptions(
    config: DiditConfig(languageCode: 'es'),
  ),
);

switch (result) {
  case BankLinkSuccess(:final linkId, :final connectionId):
    // A convenience only: the webhook and GET /v3/bank/links/{id}/ are authoritative.
    print('Connected $linkId ($connectionId)');
  case BankLinkExit(:final reason, :final step):
    // closed, cancelled, bankUnavailable, expired or failed
    print('Ended: ${reason.name}, step: ${step ?? 'none'}');
}
```

A link that has already finished cannot be opened again: the service answers `410 link_ended` with the link's status (`completed` or `failed`), the native SDK shows the matching ending, and the result is a `failed` exit. `409 link_already_redeemed` only means the link is open in another instance.

### Resume after the bank

Only the bank's own sign-in page opens in the system browser sheet. When the person comes back through your registered app link or universal link, hand the address to the SDK, unchanged:

```dart
// From onOpenURL (iOS) / the intent (Android): true when it was a Bank Link return.
final handled = await DiditSdk.handleBankLinkReturn(uri.toString());
```

If the app was closed while the person was at their bank, pick the link up on startup or when the app returns to the foreground. The same step is restored and the result carries `resumed: true`; `null` means there was nothing to resume.

Calling it from both places is safe: while one resume is in flight, a second call gets the same future and native is asked once. While a resume or a presented link is in flight, `presentBankLink` settles as a `failed` exit without opening a second link.

```dart
final resumed = await DiditSdk.resumeBankLink();
if (resumed is BankLinkSuccess) {
  print('Resumed ${resumed.linkId}, replayed: ${resumed.resumed}');
}
```

### Events

`DiditSdk.bankLinkEvents` is a broadcast stream of `BankLinkEvent`, with the same names and payload keys as native and the web SDK. `success` and `exit` arrive on the stream and also settle the `presentBankLink` future, exactly once.

| Event | Payload keys |
|-------|--------------|
| `opened` | `link_id`, `mode`, `access`, `presentation` |
| `consent_shown` | `link_id`, `consent_version` |
| `consent_accepted` | `link_id`, `consent_version` |
| `institution_selected` | `link_id`, `institution_id`, `country` |
| `bank_redirect` | `link_id`, `via` |
| `bank_returned` | `link_id`, `result` |
| `accounts_selected` | `link_id`, `count` |
| `success` | `link_id`, `connection_id`, `check_id` |
| `exit` | `link_id`, `reason`, `step` |
| `error` | `link_id`, `code` |

Events carry ids only: never a name, a token, an email or an account number. A name a newer native SDK adds reaches the stream as it is. Once a bank is picked, the native screens show its name from the session state (`detail.institution_name`); the stream still carries only its `institution_id`.

## Verification Results

> **The result in the app is only for the screen.** Grant access only on your server, after the signed [webhook](https://docs.didit.me/integration/webhooks) or a server call to the Didit API confirms the status.

Both `startVerification` and `startVerificationWithWorkflow` return a `Future<VerificationResult>`. The result is a sealed class — use pattern matching to determine the outcome.

### Result Types

| Type | Description | Fields |
|------|-------------|--------|
| `VerificationCompleted` | Verification flow completed | `session` (always present) |
| `VerificationCancelled` | User cancelled the flow | `session` (optional) |
| `VerificationFailed` | An error occurred | `error` (always present), `session` (optional) |

### SessionData

| Property | Type | Description |
|----------|------|-------------|
| `sessionId` | `String` | The unique session identifier |
| `status` | `VerificationStatus` | `approved`, `pending`, or `declined` |

### VerificationError

| Property | Type | Description |
|----------|------|-------------|
| `type` | `VerificationErrorType` | Error category (see table below) |
| `message` | `String` | Human-readable error description |

### Error Types

| Error Type | Description |
|------------|-------------|
| `sessionExpired` | The session has expired |
| `networkError` | Network connectivity issue |
| `cameraAccessDenied` | Camera permission not granted |
| `notInitialized` | SDK not initialized (Android only) |
| `apiError` | API request failed |
| `retryBlocked` | Maximum verification attempts reached; the session comes back as `declined` |
| `unknown` | Other error with message |

### Complete Result Handling Example

```dart
import 'package:didit_sdk/sdk_flutter.dart';

Future<void> verify(String token) async {
  final result = await DiditSdk.startVerification(token);

  switch (result) {
    case VerificationCompleted(:final session):
      switch (session.status) {
        case VerificationStatus.approved:
          print('Approved! Session: ${session.sessionId}');
          // Show the outcome. Grant access on your server, not here
        case VerificationStatus.pending:
          print('Under review. Session: ${session.sessionId}');
          // Show "verification in progress" UI
        case VerificationStatus.declined:
          print('Declined. Session: ${session.sessionId}');
          // Handle declined verification
      }

    case VerificationCancelled(:final session):
      print('User cancelled.');
      if (session != null) {
        print('Session: ${session.sessionId}');
      }
      // Maybe show retry option

    case VerificationFailed(:final error):
      print('Error [${error.type}]: ${error.message}');
      // Handle error — show retry or contact support
  }
}
```

## API Reference

### `DiditSdk.startVerification(token, {config})`

Start verification with an existing session token.

| Parameter | Type | Required | Description |
|-----------|------|----------|-------------|
| `token` | `String` | Yes | Session token from the Didit API |
| `config` | `DiditConfig?` | No | SDK configuration options |

Returns: `Future<VerificationResult>`

### `DiditSdk.startVerificationWithWorkflow(workflowId, {...})`

Start verification by creating a new session with a workflow ID (Unilink Integration).

| Parameter | Type | Required | Description |
|-----------|------|----------|-------------|
| `workflowId` | `String` | Yes | Workflow ID that defines verification steps |
| `vendorData` | `String?` | No | Your user identifier or reference |
| `config` | `DiditConfig?` | No | SDK configuration options |

Returns: `Future<VerificationResult>`

### `DiditSdk.submitTransaction(transactionToken, transaction, {options})`

Submit a transaction directly from the device. Requires a transaction SDK token minted by your backend via `POST /v3/transactions/sdk-token/`. Device intelligence is attached automatically. `autoLaunchAction` (default `true`) auto-launches only a required wallet-ownership widget and invokes `options.onTransactionUpdated` with the refreshed transaction once it completes; a required `verification_session` action is never auto-launched and is instead returned on `result.actionRequired` for your app to launch with its own Didit verification integration. Full guide: [SDK Transaction Submission](https://docs.didit.me/transaction-monitoring/sdk-transaction-submission).

| Parameter | Type | Required | Description |
|-----------|------|----------|-------------|
| `transactionToken` | `String` | Yes | Transaction SDK token (sent as `X-Transaction-Token`) |
| `transaction` | `DiditTransactionPayload` | Yes | Transaction payload (`txnId` required; `info`, `subject`, `counterparty`, `travelRule`, ...) |
| `options` | `DiditTransactionOptions` | No | `baseUrl`, `autoLaunchAction` (default `true`), `onTransactionUpdated` callback |

Returns: `Future<DiditTransactionResult>` with `transactionId`, `status`, `travelRuleStatus`, and `actionRequired`.

Throws: `DiditTransactionException` with `code` set to `invalid_token`, `expired_token`, `validation` (see `fieldErrors`), or `network`.

```dart
try {
  final result = await DiditSdk.submitTransaction(
    sdkToken,
    DiditTransactionPayload(
      txnId: 'order-123',
      type: 'crypto',
      info: DiditTransactionInfo(
        direction: 'outbound',
        amount: 0.25,
        currency: 'ETH',
      ),
      travelRule: DiditTravelRule(required: true),
    ),
    options: DiditTransactionOptions(
      onTransactionUpdated: (updated) => print('Refreshed: ${updated.status}'),
    ),
  );
  print('${result.transactionId} ${result.actionRequired?.type}');
} on DiditTransactionException catch (e) {
  print('${e.code} ${e.fieldErrors}');
}
```

If `result.actionRequired` is a `verification_session`, launch it yourself with the SDK's own verification flow:

```dart
final action = result.actionRequired;
if (action?.type == DiditTransactionActionRequired.typeVerificationSession &&
    action?.sessionToken != null) {
  final verification = await DiditSdk.startVerification(action!.sessionToken!);
  // Handle verification, then call DiditSdk.getTransaction to re-fetch status.
}
```

### `DiditSdk.getTransaction(transactionToken, transactionId, {options})`

Fetch the current state of a transaction previously submitted with the same token.

| Parameter | Type | Required | Description |
|-----------|------|----------|-------------|
| `transactionToken` | `String` | Yes | Transaction SDK token |
| `transactionId` | `String` | Yes | `transactionId` returned by `submitTransaction` |
| `options` | `DiditTransactionOptions` | No | `baseUrl` override |

Returns: `Future<DiditTransactionResult>`

### `DiditSdk.presentBankLink(token, {options})`

Open a Bank Link with the link's `client_token`. The native SDK draws every screen.

| Parameter | Type | Required | Description |
|-----------|------|----------|-------------|
| `token` | `String` | Yes | The link's `client_token` (`blt_...`) from your backend |
| `options` | `BankLinkOptions?` | No | `config` (`DiditConfig`) for language, fonts and logging |

Returns: `Future<BankLinkResult>`: a `BankLinkSuccess(linkId, connectionId?, checkId?, resumed)` or a `BankLinkExit(reason, step?, resumed)`; `reason` is `closed`, `cancelled`, `bankUnavailable`, `expired` or `failed`. A bridge failure settles as `failed`, never as an exception, and a second call while a link is open resolves the same way without opening a second link.

### `DiditSdk.resumeBankLink()`

Pick up a link whose bank trip outlived the app, restoring the step the person was on.

Returns: `Future<BankLinkResult?>`: the replayed result with `resumed: true`, or `null` when nothing is pending. A call while a resume is in flight returns that same future; a call while a presented link is open returns `null` without reaching native.

### `DiditSdk.handleBankLinkReturn(url)`

Hand the SDK an address the app was opened with. `url` is passed on unchanged.

Returns: `Future<bool>`: `true` when the address was a Bank Link return.

### `DiditSdk.bankLinkEvents`

The events of the running link, as a broadcast `Stream<BankLinkEvent>`; each event has a `name` and a `Map<String, Object?> data`.

## Running the Example App

The repository includes a fully functional example app.

### iOS

```bash
cd example
flutter pub get
cd ios && pod install && cd ..
flutter run
```

To run on a real device, open `example/ios/Runner.xcworkspace` in Xcode, configure your signing team, and select your device.

To build the native SDK from a DiditSDK source tree instead (the directory holding `DiditSDK.podspec`, at the version `ios/didit_sdk.podspec` pins), `export DIDIT_SDK_IOS_SOURCE=/path/to/sdk` before `pod install` and `flutter run`. To run the Location step in the example, also `export DIDIT_SDK_IOS_LOCATION_ENABLED=true` (the same name works for the binary podspec and for a source tree). The example app's Info.plist already carries the location usage strings, in English and Spanish.

The example app starts verification in Hebrew; pick another language with `flutter run --dart-define=DIDIT_LANGUAGE=es`.

### Android

```bash
cd example
flutter pub get
flutter run
```

## License

Copyright (c) 2026 Didit. All rights reserved.
