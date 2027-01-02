## 4.19.3

All four verification packages use iOS 4.19.3 and Android 4.19.3. This update includes native camera fixes: on iPhone, "Try again" after a photo that could not be sent opens the camera without a delay, and on Android the camera is released at once when the app pauses or the step is left. The Dart API is unchanged.

If you also use `didit_auth`, upgrade it to 0.1.5 and rebuild your app.

## 4.19.2

All four verification packages use iOS 4.19.2 and Android 4.19.2. This update includes native camera fixes. The Dart API is unchanged.

If you also use `didit_auth`, upgrade it to 0.1.4 and rebuild your app.


## 4.19.0

All four verification packages use iOS 4.19.0 and Android 4.19.0.
The Dart API is unchanged.

- Phone and email steps: the number is grouped while the person types, digits in any script are accepted, and the fields and channel choice are easier to read.
- Biometric consent and "How your data is used" are easier to read, also on small phones.
- Bank step: banks that open Didit's own sign-in page now open from the app, and the receipt appears as soon as the bank confirms the accounts.
- Document camera: the preview no longer turns black while the camera starts.


## 4.18.2

All four verification packages use iOS 4.18.2 and Android 4.18.1.
The camera moves more smoothly between steps and takes clearer document photos.
The Dart API is unchanged.

- Android shows biometric consent on one screen with a link to the policy and no checkbox.
- After the front of a two-sided document is accepted, Back no longer returns to front capture. For Russian internal passports, the second capture asks for the page with the issue date.
- Sandbox uploads offer matching samples and no longer submit a previously selected file when you choose a sample.
- Questionnaire dropdowns fall back to the base language and then English when a translation is missing.
- The bank verification step updates the bank picker, account selection and receipts. Standalone Bank Link remains disabled by default.


## 4.18.1

Pins the iOS native SDK exactly to 4.18.1 (from 4.16.2), which also brings the iOS changes of native 4.17.0 and 4.18.0. Android stays on native 4.16.2.
No Dart API changes. The native changes run inside the existing start-verification call and return the same `VerificationResult`.

- iOS, age estimation: a selfie that cannot be completed (the capture times out, for example in low light or while the user keeps moving) returns to the selfie screen with the retry message, as on Android and the web flow. Since native 4.10.0 it left the Processing screen up with no close, back or retry.
- iOS: opening the document, selfie or face camera can no longer freeze the screen or leave a black preview when it overlaps the start of video recording.
- iOS, biometric consent: one screen with no checkbox. The agreement sentence sits right above "Agree and continue", with the policy name as a link, translated in all 54 languages.
- iOS layout: the side margin is 16 on phones (was 20) and 20 from 640 wide, and the selfie hint pill is more compact.
- iOS, two-sided documents: after the front is accepted, Back from the back screens no longer leads to a front screen, so the next photo is not sent as a front.
- iOS, Russian internal passport: the second photo asks for the page with the issue date instead of telling the user to turn the document over.
- iOS, questionnaire dropdowns: a placeholder or hint without a translation in the flow language falls back to its base language, then English, instead of showing another language.
- iOS, sandbox sessions: the sample strip offers only the sample that matches the chosen country and document type.
- iOS verification accepts supported `languageCode` values regardless of case or hyphen versus underscore, including `EN`, `pt_BR`, `zh-cn` and `ZH_TW`.

Bank Link stays a preview that is not switched on, as in 4.16.2.


## 4.16.2

Pins the iOS and Android native SDKs exactly to 4.16.2 (from 4.15.6), which also brings the changes of native 4.16.0 and 4.16.1.
The native changes run inside the existing start-verification call and return the same `VerificationResult`.

- White label: the font chosen in the console (a Google Font) is now loaded and drawn on every screen, as on the web flow. Text shows in the fallback font until it has downloaded. The console's default (Inter) keeps the SDK's own typeface, and a font set in the configuration still wins.
- White label: on a dark palette, the welcome screen's step icon tiles and privacy note use the session's Pills fill with readable text and link colours.
- Copy overrides: `document.capture.title` and `common.takePhoto` now also replace the capture choice's title and "Take a photo" row, as on the web flow.
- Selfie step: the face match intro shows the selfie's two tips under its loop, the camera keeps room between the ring and the bar, and the taken ring shows no check mark. Same as the web flow.
- Every request of the verification flow names the SDK and its version in the User-Agent.
- Android: on the camera access and no-camera cards, a button whose label wraps grows instead of being cut in half.
- Android: the flow follows the device's orientation. The SDK no longer declares a portrait lock that merged into your app's manifest.
- Android: KYB company and key-people entries not submitted yet are kept when the device rotates.

`startVerification` and `startVerificationWithWorkflow` are now single-flight, as in React Native: a repeated identical call while a verification is running gets the same result, and a different call resolves `VerificationFailed` ("A verification is already in progress.") without starting a second verification.

New Dart API, not switched on yet: Bank Link (`DiditSdk.presentBankLink`, `resumeBankLink`, `handleBankLinkReturn`). It is a preview in the native SDKs, not yet supported in production apps. In this release `presentBankLink` settles as a `failed` exit, `resumeBankLink` returns `null` and `handleBankLinkReturn` answers `false`.


## 4.15.6

Pins the iOS and Android native SDKs exactly to 4.15.6.
No Dart API changes. The native changes run inside the existing start-verification call and return the same `VerificationResult`.

- iOS: workflows with two ID document steps in a row no longer stop on "Reading your ID" after the first ID. The second ID now opens as its own step.
- ConnectID (Australia): the ConnectID screens follow the use case the business is approved for (customer onboarding, existing customer verification with bank account details, one-off identity verification), show "Available on" with the participating banks under the button and "No banking or financial information is shared" whenever no bank details are requested, and the verified screen lists every detail the bank shared.
- ConnectID: the button reads "<label> with ConnectID" (for example "Sign up with ConnectID"), with ConnectID's approved artwork for "Verify with ConnectID".

The ConnectID changes only apply when ConnectID is offered for the session.


## 4.15.5

Pins the iOS and Android native SDKs exactly to 4.15.5.
No Dart API changes. The native changes run inside the existing start-verification call and return the same `VerificationResult`.

- Workflows that ask for the same face step twice no longer list two identical selfie rows on the welcome screen. They now read "Selfie 1 of 2" and "Selfie 2 of 2".
- Questionnaire branching: an empty Else step no longer breaks SDK initialization, and the Else path no longer shows before a country is chosen.
- Bank: a failed ownership check no longer shows a linked account when the result is kept private.
- The session status connection now spreads out its reconnect delay, so many devices reconnecting after a service restart no longer arrive in synchronized waves.
- Phone: when the number typed reads as a mobile number from another country, the SDK offers the suggested number, as the web flow does.


## 4.15.4

Pins the iOS and Android native SDKs exactly to 4.15.4.
No Dart API changes. The native changes run inside the existing start-verification call and return the same `VerificationResult`.

- Document AI: the file upload option now appears first, with the "We extract ..." description under it, so people see how to upload without scrolling. Proof of Address keeps "Take a photo" and "Upload a file" together, as the web flow does.
- Android: bottom sheets now slide in from fully below the screen, rise once without overshooting, are opaque from the first frame and leave in the reverse motion. Nothing animates when the system animations are turned off.
- UAE PASS: the intro and confirmation screens now say the person's details are only compared with what the company declared, in every language.


## 4.15.3

Pins the iOS and Android native SDKs exactly to 4.15.3.
No Dart API changes. The native changes run inside the existing start-verification call and return the same `VerificationResult`.

- The Travel Rule transfer step asks for the wallet choice before Continue, resumes the company list with the earlier answer after the proof step, and guards against sending twice, as the web flow does.


## 4.15.1

Pins the iOS and Android native SDKs exactly to 4.15.1.
No Dart API changes. The native fixes below run inside the existing start-verification call and return the same `VerificationResult`.

- Travel Rule transfer steps now behave the same on the native SDKs as on the web flow.
- The result reference is shown only when the session carries one.
- Consent links accept only safe URL schemes.


## 4.15.0

Pins the iOS and Android native SDKs exactly to 4.15.0.
No Dart API changes. The native changes below run inside the existing start-verification call and return the same `VerificationResult`.

- KYB Key People: when the workflow allows it, a company listed on a stock exchange, or owned by a listed company, can declare that instead of naming a beneficial owner. It chooses the type, and can add the stock exchange, the ISIN and the listed parent company. At least one director or other senior managing official is still required.
- The native SDKs also gain DiditSignals automatic capture and DiditAuth re-authentication, both native API that these packages do not expose.


## 4.14.7

Pins the iOS and Android native SDKs exactly to 4.14.7.

No Dart API changes. The native changes below run inside the existing start-verification call and return the same `VerificationResult`.

- Device signals: the device class hash now reads the installed memory instead of its exact bytes, so the same device model gives a stable value on iOS.
- Capture integrity: genuine cameras and Xcode runs are no longer reported as injected, on iOS and Android.


## 4.14.6

Pins the iOS and Android native SDKs exactly to 4.14.6.

No Dart API changes. The native change below runs inside the existing start-verification call and returns the same `VerificationResult`.

- Phone step: the offer for another way to get the code now follows the same order as the web verification flow on iOS and Android. When the code was sent by Telegram in Russia, Kazakhstan, Uzbekistan and Kyrgyzstan, WhatsApp is offered first; everywhere else SMS is offered first.


## 4.14.5

Pins the iOS and Android native SDKs exactly to 4.14.5.

No Dart API changes. The native changes below run inside the existing start-verification call and return the same `VerificationResult`.

- Android: every SDK resource now starts with `didit_`, so the SDK no longer replaces a host app's own resources (for example `ic_close`) and a host app's strings no longer change the SDK's copy. Anyone who customized the SDK's wording by overriding its resource names should use the application's copy overrides instead (the Texts tab in Customization in the console).
- iOS: no functional change; the version stays aligned.


## 4.14.4

Pins the iOS and Android native SDKs exactly to 4.14.4.

No Dart API changes. The native change below runs inside the existing start-verification call and returns the same `VerificationResult`.

- iOS and Android: Bank iD sign-in button on the method list, in Bank iD's official form. Czech sessions get the two-part verify button, every other country the logo alone, and the sign-in opens in the system browser.


## 4.14.3

Pins the iOS and Android native SDKs exactly to 4.14.3.

No Dart API changes. The native change below runs inside the existing start-verification call and returns the same `VerificationResult`.

- iOS: the selfie result screens show the sandbox banner only for sandbox sessions. Live sessions showed "SANDBOX · Test data only" there. Android has no functional change; the version stays aligned.


## 4.14.2

Pins the iOS and Android native SDKs exactly to 4.14.2.

No Dart API changes. The native changes below run inside the existing start-verification call and return the same `VerificationResult`.

- Both platforms: on the phone step, when the verification code cannot reach the person (the call failed or the number cannot be reached), the code screen now says so, with Change number and Try again / Call me again, instead of waiting forever. Telegram is offered first in Russia, Kazakhstan, Uzbekistan and Kyrgyzstan. The welcome and business verification start titles keep the form of address of the rest of the screen in Spanish, Catalan and Hebrew. In all 54 languages.
- Android: the Google Wallet step shows a generic wallet icon instead of the Google Wallet logo.


## 4.14.1

Pins the iOS and Android native SDKs exactly to 4.14.1.

No Dart API changes. The native changes below run inside the existing start-verification call and return the same `VerificationResult`.

- Both platforms: on the e-signature step, when the signing code could not be sent (the request was refused, a new code was asked for too soon, or there was no connection), the screen that asked for it stays, with a line that says why and a countdown to when the person can try again, instead of the generic error screen. The code screen says when the code could not be checked and checks the six digits as soon as they are typed; on Android it offers to fill in the code from the SMS with the person's consent. In all 54 languages.


## 4.14.0

Pins the iOS and Android native SDKs exactly to 4.14.0.

No Dart API changes. The native changes below run inside the existing start-verification call and return the same `VerificationResult`.

- Both platforms: phone verification offers a voice call (a call that reads the code out) for countries that list it, with "Get a call instead", "Call me with the code" and "Call again".
- Both platforms: signing documents at the qualified level (QES) says the qualified trust service provider texted the code, shows "Send a new code" after a provider failure, "Signing has ended" for an identity the qualified level cannot use, its own screen for a document that is too large, and a test-signature screen in the sandbox.
- Both platforms: ConnectID's Representative model names the roles and the client's logo before the bank list, asks for an explicit consent, and ends on a "Verified with ConnectID" screen with the shared details.
- Both platforms: UAE PASS uses the official "Sign in with UAE PASS" button, its opening, checking and confirmed screens, and the mandated messages for a cancelled, failed or unverified sign-in.
- Both platforms: the "Asked to redo" screen matches the web flow and the email, with one "step: reason" line per step to redo and an "Already done" line, in all 54 languages.


## 4.13.2

Pins the iOS and Android native SDKs exactly to 4.13.2. Native 4.13.1 was an Android-only interim release with the welcome screen change below; this release brings it to iOS too.

No Dart API changes. The native changes below run inside the existing start-verification call.

- Android: the plugin builds with Android Gradle Plugin 9 and its built-in Kotlin. It applies the Kotlin Gradle Plugin only when built-in Kotlin is off (AGP 8, or AGP 9 with `android.builtInKotlin=false`), so AGP 9 apps no longer fail or warn about it.
- iOS: a photo requested from a camera that opens but delivers no frames no longer crashes the host app. Every photo request first checks for a running camera session with an active video connection, and the screen shows its camera error or skip instead.
- Android: on the ID lookup selfie, a photo request from a camera that delivers no frames ends in the screen's camera error after 5 seconds instead of waiting forever.
- Both platforms: on the welcome screen, while the list of steps goes on below its bottom fade, a round "Scroll down" button sits horizontally centred on the list (also in right-to-left languages), as in the web flow. A tap scrolls the list down, the button hides at the end of the list and while a sheet is open, and it is a named, accessible button in every language the SDK supports.


## 4.13.0

Pins the iOS and Android native SDKs exactly to 4.13.0.

No Dart API changes. The changes below run inside the existing start-verification call.

- Both platforms: in the phone step, every +1 (US and Canada) number shows a short carrier disclosure under "Send code" ("Standard message and data rates may apply") with links to the SMS Terms and the Privacy Policy, in the person's language.
- Both platforms: the selfie oval now fits above its controls on short screens, and the green "Done" pill, the "Got it" after a document photo and the "Selfie taken" screen are gone: a captured photo goes straight to Processing.
- Both platforms: when document capture is only the fallback and a digital ID wallet leads, the wallet's launch screen offers the wallet alone, and a wallet retry keeps the verification open without a document link.
- Both platforms: a flag is drawn for every country code the backend can send, from one lookup, and never the wrong one.
- Both platforms: a sandbox scenario armed on an already started session now shows the backend's reason instead of a generic error.
- Android: the Credential Manager wallet reads "Verify with digital ID" (it can be answered by Google Wallet or any other Android wallet that holds a compatible ID). iOS does not offer this method.


## 4.12.2

Pins the iOS and Android native SDKs exactly to 4.12.2.

No Dart API changes. The changes below run inside the existing start-verification call.

- Both platforms: the welcome screen centres the logo (Didit's, or the customer's on white label) above the left-aligned title. iOS now draws the customer's logo 72 pt high, as Android and the web do, and the iOS resubmission screen shows the company block again.
- Both platforms: in the KYB key people step, "Add representative" opens with a representative role selected and saves the person under representatives even when the workflow switches some roles off. Before, the person could only be added as a beneficial owner and the step could not continue.
- Both platforms: in questionnaires, "Secured by" stays pinned under the button on short screens and at large text, the country picker of an address question is titled for the address, and an open dropdown takes the fields' corners.


## 4.12.1

Pins the iOS and Android native SDKs exactly to 4.12.1.

No Dart API changes. The changes below run inside the existing start-verification call.

- iOS: on an iPhone whose storage is full, the document and selfie captures keep their video. The camera's movie recording stopped at its first frame there and the SDK uploaded clips with no video, so the verification had no document, selfie or full session video. The SDK now records those captures in memory, and never uploads a recording without video frames.
- Both platforms: a server answer that lags two polls behind an early answer no longer reopens the step that was just answered, such as the NFC, selfie or document step, matching the web flow.


## 4.12.0

Pins the iOS and Android native SDKs exactly to 4.12.0.

No Dart API changes. The changes below run inside the existing start-verification call.

- Both platforms: wallet logos for every digital ID wallet the web flow shows (Mobile-ID, ConnectID, FTN, OneID, Bank iD, MojeID, FranceConnect, Auðkenni, the Estonian ID-card, GOV.UK Wallet), on the same white or black plate as the web.
- Both platforms: capture hints that say what to do when auto-capture is not running, a selfie detector that gives up shows the shutter at once, the welcome keeps its legal sentence pinned at large text sizes, the step label stays on one line, and a refused session start no longer offers a retry that cannot work.
- Both platforms: Switch camera beside the shutter on the document and selfie cameras, with Upload moved into Tips; the selfie camera gets the document camera's shutter row with Tips, the hint above the row and "Step 2 of 4 · Selfie".
- Android: the Select camera sheet names cameras "Front camera" and "Back camera", numbered "Back camera 2" when a side has several, in every language.
- Both platforms: nothing is captured automatically while a sheet is open over the document or selfie camera (Tips, Select camera, the exit confirmation). Detection pauses, and a capture needs the full stable hold again once the sheet closes.


## 4.11.0

Pins the iOS and Android native SDKs exactly to 4.11.0. This release also carries everything planned for 4.10.0, which was never published to pub.dev.

- Both platforms: the redesigned flow shell, with a new top bar, progress in words, a rebuilt welcome screen and clearer error messages.
- Both platforms: Bank verification never ends in a dead end. Countries without a bank route offer a statement upload or continuing without a bank, and an account check counts its own attempts.
- iOS: document capture focuses reliably on close-up cards.
- Both platforms: automatic capture is available in every variant, using the Didit tiny detectors (TensorFlowLite on iOS and MediaPipe on Android are removed). The `autodetection` variant and the `didit_sdk_autodetection` package are deprecated and identical to `core` / `didit_sdk_core`; switch to `didit_sdk_core`. The Android `didit-sdk-autodetection-play` artifact is no longer published.
- New native steps run inside the existing start-verification call, with no new Dart API:
  - Bank verification: the person approves in the system browser, on the bank's page or a page Didit hosts. No setup.
  - Location verification: on iOS it is opt-in with `$DiditSdkIosLocationEnabled = true` in your Podfile (or `DIDIT_SDK_IOS_LOCATION_ENABLED=true`), which selects the `DiditSDK/All-Location`, `Core-Location` or `NFC-Location` subspec; Swift Package Manager cannot select it through this plugin yet. On Android `didit-sdk-core` declares `ACCESS_FINE_LOCATION` and `ACCESS_COARSE_LOCATION`; remove them with `tools:node="remove"` if you never run the step. Without it the step reports that the device cannot place the person. See the README for the Info.plist purpose strings.
  - Electronic signature (Sign documents).
  - Biometric consent, when Didit's backend requires it.
- Both platforms: a "No camera found" screen with a Copy link action. Verification steps the SDK version does not support show update-app guidance and return a failed result.
- iOS: the native framework is smaller because translations moved out of the binary. A verification ended by reaching the maximum number of attempts is reported as `retryBlocked` instead of `unknown`.
- Both platforms: active liveness recovers when its completion callback is missed or arrives late, instead of waiting or returning to the intro.
- Android: the native artifacts need Kotlin 2.1.10+, Android Gradle Plugin 8.6.0+, Gradle 8.7+ and JDK 17.


## 4.9.1

Pins the iOS and Android native SDKs exactly to 4.9.1.

- Both platforms: the document and proof of address country pickers open on the country detected from the user's IP address. When that lookup finished after the screen appeared, they used to stay on the first country in the list (Afghanistan); they now switch to the detected country, without overriding a country set in the session or one the user picked (#23).
- Android: a questionnaire's section header and fields are shown in the SDK language. A questionnaire authored in one language with translations no longer shows its default-language header above translated fields.
- Android: NFC passport scanning no longer crashes with a missing `org.jmrtd.BACKey` class in the `didit_sdk` (all features) package.
- Both platforms: improved Russian and Kyrgyz verification copy.


## 4.9.0

Adds the opt-in `showLanguageSelector` configuration option.

When enabled, users can change the verification language from the welcome screen using the same compact, searchable selector as the web verification flow.
The selector remains hidden by default.

Pins the iOS and Android native SDKs exactly to 4.9.0.


## 4.8.0

- Native SDKs 4.8.0 on both platforms.
- Both platforms: ID verification methods. A country whose configuration offers a national ID-number lookup, a wallet sign-in, or both now presents them next to document capture on one entry screen, with each alternative route under its own heading. The lookup collects the fields that country asks for, validates them on the device, and falls back to document capture when the configuration allows it. This is the flow the web widget already ran.
- Both platforms: a rejected questionnaire submit now shows the reason the backend gave instead of a generic failure.
- iOS: every document row on the ID verification methods entry screen draws its own artwork instead of one generic page glyph, and a missing asset now draws an unmistakable placeholder rather than a plausible substitute symbol.
- Android: a workflow with two ID steps in a row no longer keeps the first step's screen over the second.
- Android: an ID-number lookup is never sent twice from one tap. Lookup and wallet-start requests are one-shot, so a connection failure no longer spends a second registry attempt before the flow sees the first fail.

## 4.7.5

- Native SDKs 4.7.5 on both platforms: iOS moves from 4.7.2 to 4.7.5, Android from 4.7.4 to 4.7.5.
- Both platforms: KYB company search now falls back to manual company entry when the business registry reports that it has no coverage for the selected country, not only when the registry is unavailable. That response previously left the user on the search screen with an error and a search that could never succeed.
- Both platforms: the KYB country pickers on the company search, confirmation and manual-entry screens now list only the registry-enabled countries resolved for the session, instead of every ISO country. Sessions from a backend that does not send the resolved list keep the previous behaviour unchanged.
- Both platforms: questionnaire questions defined on a workflow graph node now render and submit using the graph node's input type instead of the stale type on the static section item, so a question the graph defines as an upload renders the upload control and is submitted through the multipart file path.
- Android: passive liveness no longer fails with `UNEXPECTED_CAMERA_ERROR` on devices that expose usable cameras but no front lens. Camera options are now built from the cameras CameraX will actually bind, so such a device no longer falls back to requesting a front camera that cannot bind.
- Android: the front-camera selfie taken during document-front capture is now bounded and retried - up to 3 attempts within an 8 second budget, failing fast on permanent device facts such as a missing front lens, and reporting a typed failure reason instead of an opaque null. A camera that never called back previously left the capture suspended forever, so the back-camera preview stayed blank with no error.
- Android: document capture no longer reports `CAMERA_TIMEOUT` while it is still waiting for the camera permission dialog or for the front-camera selfie pre-capture. The stall timer is armed only once the preview can exist, so it no longer spends its restart attempts tearing down a session that is still binding.

## 4.7.4

- Android native SDK 4.7.3 -> 4.7.4. Active liveness now keeps the camera view visible while the camera pipeline starts up, fixing the Android 16 / API 36 preview starvation where `cameraReady` fired but no camera preview ever appeared.
- iOS: no changes - still pinned to native SDK 4.7.2, which has no 4.7.4 release. The fix was specific to Android camera startup.

## 4.7.3

- Android native SDK 4.7.3. Fixes the "Try Again", "Scan the front" and "Scan Back" buttons doing nothing on the upload status sheets on physical Android devices (didit-protocol/sdk-android#8). The sheets' full-screen touch-blocking overlay consumed every pointer event, and Compose cancels a button's in-progress tap when an ancestor consumes a MOVE event - which a real finger tap always produces between DOWN and UP. Emulator mouse clicks have no MOVE in between, so the flow only broke on real hardware.
- iOS: no changes - still pinned to native SDK 4.7.2, which has no 4.7.3 release. The bug was specific to Jetpack Compose touch dispatch.

## 4.7.2

- Native SDKs 4.7.2 on both platforms.
- Both platforms: a document or proof-of-address upload that never reached the server no longer leaves the flow spinning. An upload proven not to have been delivered is now reported as a failure with a retry, and the recovery poll that follows a genuinely ambiguous upload is bounded instead of running forever against a server the device cannot reach.
- Both platforms: per-step welcome copy overrides (`welcome.step.document`, `welcome.step.selfie`, `welcome.step.questionnaire`) now resolve against their own workflow step instead of always the first one.
- Android: fixes a crash on the completion screen as the result icon's animation settled (observed on Android 16).

## 4.7.1

- Native SDKs 4.7.1 on both platforms.
- iOS: fixes consumer builds failing with `no such module 'TensorFlowLite'` - the 4.7.0 `all` and `autodetection` binaries leaked an internal import into their Swift interface (didit-protocol/sdk-ios#9). The dependency is implementation-only again and the release pipeline now gates on the emitted interface.
- Android: process-death capture recovery no longer resurrects a dead flow, and its diagnostics are attributable.
- Both platforms: `welcome.title` copy overrides now apply on whitelabel apps.
- The device locale is now propagated into the verification session when no `languageCode` is set; explicit Hebrew (`he`, with legacy `iw` normalized) is preserved for token and workflow sessions.

## 4.7.0

- Native SDKs 4.7.0 on both platforms.
- iOS: document and face auto-capture now run on a leaner TFLite engine instead of MediaPipe - about 12 MB smaller to download and roughly 8.5 MB smaller inside the app, detection behavior verified frame-for-frame identical on a physical-device matrix before release, and document inference about 40% faster.
- iOS: auto-capture inference degrades gracefully through a runtime retry ladder; total engine failure still falls back to manual capture, never a crash.
- Android: the native SDK gained an optional `didit-sdk-autodetection-play` artifact that runs auto-capture on the Google Play services ML runtime (~43 MB smaller universal APK). This package's `diditSdkAndroidVariant` options are unchanged in this release; wrapper-level opt-in support is planned as a follow-up.
- Both platforms: new session diagnostics (engine selection and inference latency) help support teams pinpoint device-specific capture issues.

## 4.6.0

- Native SDKs 4.6.0 on both platforms.
- Smaller SDK: every iOS variant is 7 to 8 MB smaller on device - build metadata and unused media are no longer embedded in the shipped frameworks.
- Android: WalletConnect wallet-signing now ships as the optional `me.didit:didit-sdk-wallet` artifact instead of being bundled in `didit-sdk-core`, shrinking every integration that does not use it and dropping its JitPack-only dependencies from slim variants. The full `didit-sdk` bundle (the `all` variant) is unchanged. Slim-variant apps that use native wallet signing must add the new artifact; without it, wallet-ownership flows complete in the browser instead.
- iOS: NFC chip-read failures now surface as localized errors in the scan sheet and are reported as session events for server-side visibility.
- Both platforms: support for application-scoped copy overrides.
- iOS: improved camera diagnostics during liveness capture.

## 4.5.3

- Android: fixed a hard crash of the host app right after passive-liveness selfie capture on high-megapixel cameras (reported on Samsung Galaxy S25 Ultra): captured face images are now capped at 4096px before processing and upload, and video segment recorder finalization is hardened so a codec failure can no longer take the process down.
- Android: if a capture ever does kill the app process, the SDK now detects it on the next launch and reports a `CAPTURE_PROCESS_DEATH` diagnostic event, making these crashes visible server-side instead of silent.
- Android: Hebrew localization now loads the complete translation set - previously large parts of the flow fell back to English.
- iOS: no source changes (rebuilt at 4.5.3 for version lockstep).
- Fixed the iOS Swift Package Manager manifest pinning native DiditSDK 4.5.0: wrapper releases built with SPM since 4.5.1 silently shipped native 4.5.0. SPM builds now get the declared native version.

## 4.5.2

- Android: fixed a fatal `NoSuchMethodError` crash (`FlowLayoutKt.FlowRow`) in host apps that resolve Jetpack Compose 1.8+/1.9, hit at the selfie upload sheet and in KYB screens (didit-protocol/sdk-react-native#33). The native SDK no longer uses experimental Compose layout APIs, making it binary-compatible with any host Compose version from its 1.7 floor upward.
- iOS: no changes (rebuilt at 4.5.2 for version lockstep).

## 4.5.1

* Native SDKs 4.5.1 on both platforms: the white-label page background now fills the top and bottom safe areas on iOS (fixes the letterboxed look on custom dark themes), and the status bar / system bar icon style follows the theme background on both platforms, with a camera-screen override so icons stay readable over camera previews.

## 4.5.0

* Native SDKs 4.5.0 on both platforms: the image-capture review screen now defaults to off, matching the backend, so a capture is no longer stranded behind a confirm step the workflow never enabled
* iOS: the front-camera document preview no longer shows mirrored when the camera session finishes configuring after the view is built
* Android: SMS OTP one-tap autofill, plus device and runtime integrity signals for injection-attack detection
* Both platforms: RTL layout and Arabic support
* Android: the minimum is now declared as API 23 on every module. That was always the real floor, set by Reown AppKit inside the native core, and modules previously declaring 21 could not actually be consumed at that level
* All Didit SDKs now share the same version number

## 4.4.1

* Native SDKs 4.3.1 on both platforms: the face flow no longer resets to its intro screen when the upload response advances within the face family (FACE_MATCH / AGE_ESTIMATION); the flow now waits for the backend to settle and navigates once

## 4.4.0

* The smaller native SDK variants are now available under BOTH Swift Package Manager and CocoaPods via standalone packages with an identical Dart API: `didit_sdk_core` (manual capture only, iOS 13.0+), `didit_sdk_autodetection` (automatic capture without NFC, iOS 13.0+), and `didit_sdk_nfc` (NFC without automatic capture, iOS 15.0+). Depend on exactly one of the `didit_sdk` packages; each variant package pins the matching native SDK on both iOS and Android.
* `didit_sdk` itself is unchanged (full native SDK by default) - existing Swift Package Manager and CocoaPods setups, including `$DiditSdkIosVariant`, keep working as before.
* No Dart API changes.

## 4.3.1

* iOS: Swift Package Manager support. The plugin now ships a Swift package alongside the existing CocoaPods podspec, so apps built with Flutter's SPM mode consume the native DiditSDK automatically with no Podfile configuration. The SPM integration installs the complete native SDK (`all` variant) and requires an iOS 15.0+ deployment target; CocoaPods integration and variant selection are unchanged.
* iOS: the privacy manifest (PrivacyInfo.xcprivacy) is now bundled with the plugin on both integration paths.

## 4.3.0

* Native SDKs 4.3.0 on both platforms: redesigned document/face upload status with a full-screen, theme-native view and an animated per-character "thinking" status line (localized), per-country document type ordering, KYB UBO/shareholder role hiding, un-mirrored front-camera preview, and capture/build fixes
* iOS: the native dependency was still pinned to 4.1.0 in the 4.2.0 release, so iOS apps never received the 4.2.0 sandbox test-mode features; the pin now correctly tracks the native release (4.3.0)
* Android: the plugin now injects the JitPack repository alongside the Didit Maven repository, fixing resolution of the SDK's transitive wallet dependencies (Reown/WalletConnect, KEthereum)

## 4.2.0

* Sandbox (test-mode) support in the native SDKs: banner on every screen, bundled sample documents for ID/POA/Document AI uploads, scenario picker with Verified / Needs review / Declined outcomes, any-value guidance on email and phone steps
* Update native iOS SDK to 4.2.0
* Update native Android SDK to 4.2.0

## 4.1.0

* Update native iOS SDK to 4.1.0
* Update native Android SDK to 4.1.0
* Native wallet-ownership verification flow and transaction submission (`submitTransaction` / `getTransaction`) with required-action auto-launch (both platforms); Android also includes WalletConnect message signing
* New document quality-check screen before upload, and the full-color Didit logo with SVG white-label support (both platforms)
* KYB company search now uses two separate fields — company name and registration number — instead of a single unified query (both platforms)
* Requests now send an `X-Didit-Device-Model` header used for backend IP-analysis / device identification (both platforms)
* Fixes: passive liveness no longer gets stuck after tapping Continue and records correctly on iPhone 17 (iOS); front-camera document images are no longer mirrored on upload; the KYB processing screen could stall and the colored logo rendered incorrectly on some devices (Android)
* No breaking changes to the public Flutter API

## 4.0.9

* Update native iOS SDK to 4.0.9
* Update native Android SDK to 4.0.9
* Questionnaire: fields are now validated against their expected format before the step can be submitted, with a localized inline error message shown on invalid input (both platforms)
* Questionnaire: improved the inline validation error UI/UX for text, number, and text-area fields (both platforms)
* KYB key people: the person/company editor now shows company-appropriate labels and placeholders (company name, country of incorporation), and the key-people field definitions are parsed whether the backend returns them as strings or objects — preventing a deserialization crash (Android)
* Add internal front-camera orientation diagnostics (LOG telemetry) to investigate the iPhone 17 / Center Stage preview and recorded-video rotation — no user-facing change (iOS)
* No breaking changes: this release tracks the native 4.0.9 SDKs with no Flutter API changes

## 4.0.8

* Update native iOS SDK to 4.0.8
* Update native Android SDK to 4.0.8
* Add the Document AI verification step — prompts the user to upload the requested document(s) for AI-based data extraction, localized across all supported languages (both platforms)
* KYB: the document-upload step now lists the fields the uploaded document must clearly show (company name, type, incorporation date, jurisdiction of registration, registered address), and the key-people ownership percentage is now optional unless the session marks it required (both platforms)
* Fix passive-liveness video recorded horizontally stretched on iPhone 17 / 17 Pro / 17 Pro Max — the new Center Stage front sensor is now pinned to a portrait orientation (iOS)
* Fix the active-liveness face intro screen briefly appearing behind the processing overlay when the liveness step finishes (iOS)
* Correct the success and failure status texts shown after a face (liveness) upload (iOS)
* Hide the document detection corner guides when auto-detection isn't bundled (Core/NFC variants) or fails to load — only the static document frame guide remains (both platforms)
* Fix a KYB company-select crash when the registry returns accounts/industries as an object/string instead of an array (Android)
* No breaking changes: this release tracks the native 4.0.8 SDKs with no Flutter API changes

## 4.0.6

* Update native iOS SDK to 4.0.6
* Update native Android SDK to 4.0.6
* iOS: fix the App Store privacy-manifest rejection ITMS-91061 (and the sibling signature check ITMS-91065) for `OpenSSL.framework` — the native SDK now resolves OpenSSL-Universal 3.3.3001, which ships its own `PrivacyInfo.xcprivacy` and code signature; the NFC dependency `NFCPassportReader` was bumped 2.1.2 → 2.3.0 and verified end-to-end against a real chip read. No API change
* Android: add PACE (Password Authenticated Connection Establishment) support for NFC passport / ID chip reading
* KYB on both platforms: new company card, key-people and associated-parties screens, with key-people reuse across steps
* KYB on both platforms: a country-style US state selector in company search and confirmation (Android replaces the old state dropdown; iOS adds the selector), white-labeled company country/state search inputs with a region label, and an editable company country in the confirmation view
* KYB on both platforms: key-people data is now prefilled/preserved when the preceding step is backend-only, and email is no longer required for a key person when KYC isn't required for them
* KYB fixes: company selection failing to advance on partial registry data (both platforms), company-search auto-detection (Android), and accepted-country resolution for alpha-2 codes (Android)
* Fix the backend-processing loader getting stuck on the AML screening step (both platforms)
* Fix country/region display issues: some countries showed their alpha-3 code instead of the country name (both platforms); the flag not updating when changing the selected country (iOS); dropdown chevron visibility in KYB and document country inputs (Android)
* White-label / UI fixes: incorporation date-picker colors and KYB company input caret color (Android); document back-scan preview rotation, country/state picker search-icon visibility, start-screen feature icons aligned with Android & web, phone country picker aligned with the KYB selector, and KYB button spacing/separator cleanup (iOS)
* Add Russian ID & passport document-override translations, plus a general translations refresh, on both platforms
* Fix the iOS verification UI opening twice (Flutter plugin)
* No breaking changes: this release tracks the native 4.0.6 SDKs with no Flutter API changes

## 4.0.5

* Update native iOS SDK to 4.0.5
* Update native Android SDK to 4.0.5 (Android moves directly from 4.0.3 to 4.0.5 to stay in lockstep with iOS — there was no separate native Android 4.0.4)
* iOS: fix App Store rejection ITMS-90338 — the bundled native libraries (MediaPipe's RE2 / ICU / TensorFlow Lite) are no longer exported in the framework's dyld export trie, so App Store / TestFlight uploads of apps embedding the SDK are no longer flagged for the `re2::*` private-symbol collision. No API or runtime change
* Align every input and selector to the white-label theme on both platforms (text fields, OTP, dropdowns, country/phone pickers, questionnaire fields); unselected radio buttons now use the selected color at reduced opacity so they stay visible on every theme
* Align the KYB screens to the white-label theme on both platforms: documents upload view, key-people cards and editor, the awaiting-users view, and company search/results — including status badges, low-contrast text/icons, and the "enter company data manually" link color
* Fix passive liveness on both platforms: Android no longer shows a frozen preview after capture (the camera restarts correctly on retry), iOS no longer occasionally exceeds the backend upload size limit, and face-image compression now matches the web frontend
* Android: fix the KYB accepted-countries list disappearing when navigating back to the company search
* Add Algeria-specific NFC intro videos (`DZA`) for ID and passport on both platforms; the instructional video is now resolved from the document's detected country
* iOS: suppress the camera shutter sound on still capture (iOS 18+, where allowed) and fix a stretched / rotated front-camera preview on newer devices
* No breaking changes: this release tracks the native 4.0.5 SDKs with no Flutter API changes

## 4.0.4

* Update native iOS SDK to 4.0.4
* iOS: improve the post-active-liveness loader — dismiss the liveness WebView immediately on success and show the native processing/success sheet over an opaque background, then cross-fade into the next step, removing the residual blank/flash that could appear between active liveness and the next step
* Android SDK unchanged at 4.0.3
* No breaking changes: no Flutter API changes

## 4.0.3

* Update native Android SDK to 4.0.3
* Update native iOS SDK to 4.0.3
* Pin both native SDKs to an exact `4.0.3` version — the iOS dependency was previously a floating `~> 4.0`, and the iOS podspec source is now tag-pinned to `4.0.3` — so a given plugin release always resolves the same tested native SDKs on both platforms
* Add an active-liveness backend-processing loader shown natively after the liveness step while the session finishes processing on the backend — rotating localized status messages with a smooth transition into the next step (data-driven, no Flutter API change)
* Add native `Social Security Card` (`SSC`) document type support so document selectors on both platforms match the web frontend's full document list (data-driven, no Flutter API change)
* Fix front-camera document capture being saved mirrored — the captured and uploaded document image is now un-mirrored on the front lens, while the live preview and selfie/liveness capture stay mirrored as before
* Add proper retry error messaging for liveness and face-match failures, translated across all supported locales
* iOS: fix an active-liveness failure that could occur when the network connection (Wi-Fi) dropped during the liveness WebView flow
* iOS: remove the unused Location usage — the SDK no longer links `CoreLocation` or requests location, so you can drop `NSLocationWhenInUseUsageDescription` from your app's `Info.plist`
* Android: KYB document upload now only requests the required document subtypes
* Android: stop emitting a false worker-service failure log event (auto-detection not bundled, or running on API < 24, are no longer reported as errors)
* Emit a Tier-B device-class `composite_hash` fingerprint (`X-Didit-FP-Hash` header) for parity with the web SDK and the backend device-identification contract
* No breaking changes: this release tracks the native 4.0.3 SDKs with no Flutter API changes

## 4.0.2

* Update native Android SDK to 4.0.2
* Update native iOS SDK to 4.0.2
* Add native `Tax Card` (`TC`) document type support (data-driven, no Flutter API change) so document selectors on both platforms now match the web frontend's full document list, including the India `PAN Card (Permanent Account Number)` override
* Honor the session-level `expected_document_types` whitelist so a session that restricts allowed document types now applies the same filter natively on both platforms
* Add new public `CameraLens` enum (`front` / `back`) and four new `DiditConfig` options that expose the native camera configuration:
  * `defaultDocumentCamera` (defaults to native `back`) — lens used when first entering the document capture screen
  * `defaultLivenessCamera` (defaults to native `front`) — lens used when first entering the liveness (passive face) capture screen
  * `showDocumentCameraSwitchButton` (defaults to `true`) — hide to lock the user to `defaultDocumentCamera`
  * `showLivenessCameraSwitchButton` (defaults to `true`) — hide to lock the user to `defaultLivenessCamera`
  * Falls back to whichever camera is available when the requested lens isn't present on the device, and the in-capture switcher is automatically hidden on single-camera devices regardless of the `show…SwitchButton` flag
* Add three previously-unbridged `DiditConfig` options that mirror the native Configuration surface:
  * `showCloseButton` (defaults to `true`) — show the close (X) button on verification step screens
  * `showExitConfirmation` (defaults to `true`) — show a confirmation dialog when the user attempts to exit
  * `closeOnComplete` (defaults to `false`) — auto-dismiss the verification UI when complete
* Fix iOS selected-country / selected-document badges on the upload screen to use the white-label `bc-pill-text` token for the title text (was incorrectly using `bc-primary`)
* Fix iOS manual capture button disappearing after the user switches the camera mid-session on the liveness and document capture screens — the same delayed re-show timer used on first appear now also fires after each lens swap
* No breaking changes: all new `DiditConfig` fields are optional with defaults matching the native SDKs

## 4.0.1

* Fix iOS variant selection getting silently downgraded to `all` whenever `flutter build` ran. Inline env vars set on the host shell do not survive `flutter build`'s implicit `pod install`, so a `DIDIT_SDK_IOS_VARIANT=core flutter build` would still ship the full 38 MB MediaPipe binary instead of the 6 MB Core slice. The iOS variant is now selected via `$DiditSdkIosVariant` set in the host app's `ios/Podfile`, which CocoaPods re-reads on every install. `DIDIT_SDK_IOS_VARIANT` is kept as a CI fallback.
* Verified end-to-end on a Flutter Release build per variant: `core` produces a 6.0 MB DiditSDK Mach-O, `nfc` 6.6 MB, both with zero MediaPipe symbols.
* See the iOS Setup section in the README for the new snippet to copy into your `ios/Podfile`.

## 4.0.0

* Update native Android SDK to 4.0.0
* Update native iOS SDK to 4.0.0
* Add explicit native SDK variant selection on Android and iOS: `all`, `core`, `autodetection`, and `nfc`
* Keep `all` as the default full SDK variant
* Add lightweight `core` variants for apps that only need manual capture
* Add `autodetection` variants for apps that need automatic capture without NFC
* Add `nfc` variants for apps that need passport chip reading without automatic capture
* Remove legacy NFC-only variant switches in favor of explicit variant selection

## 3.7.2

* Update native Android SDK to 3.5.10
* Update native iOS SDK to 3.6.2
* Add Mongolian language support on Android and iOS
* Fix iOS start-screen EXC_BAD_ACCESS crash on iOS 13-17 caused by a Swift runtime symbol unavailable before iOS 18
* Fix Android front-camera anti-spoofing selfie capture stalling on Oppo, Realme, and Huawei devices
* Fix Android questionnaire crashes when graph branches omit optional IDs
* Improve Android header back arrow behavior in phone, email, and questionnaire flows
* Improve Android white-label colors for country selectors, questionnaire inputs, and KYB chips
* Add device fingerprint headers on Android verification API calls
* Add localized translations for special-case countries

## 3.7.1

* Update native Android SDK to 3.5.8
* Fix front camera anti-spoofing selfie capture stalling on Oppo, Realme, and Huawei devices

## 3.7.0

* Update native iOS SDK to 3.6.0
* Update native Android SDK to 3.5.7

## 3.6.0

* Update native iOS SDK to 3.4.1
* Add iOS no-NFC installation support through `DIDIT_SDK_IOS_NFC_ENABLED=false`
* Keep iOS NFC enabled by default while allowing apps to remove `NFCPassportReader`, CoreNFC-linked reader code, and OpenSSL by selecting `DiditSDK/Core`
* Document iOS privacy keys, NFC entitlements, provisioning requirements, and CocoaPods cleanup when switching NFC modes

## 3.5.0

* Update native Android SDK to 3.5.5
* Update native iOS SDK to 3.3.4
* Add native KYB verification flow support
* Add Kazakh language support and expand KYB/session translations
* Add awaiting-users flow support with full next-step routing
* Add redesigned native start screen with feature icons, legal consent, and close button
* Improve backend step recovery after interrupted, ambiguous, or failed responses
* Improve document capture quality, cropping, compression, and upload readability
* Fix verification flow getting stuck after upload fallback recovery
* Fix active liveness WebView language handling
* Fix Android document and face overflow detection
* Fix Android close button visibility and native input/text color styling
* Fix Android white-label theme flash on completion
* Add iOS SDK version/integration metadata and camera/video error LOG events

## 3.4.5

* Handle new RetryBlocked error variant from native Android SDK 3.4.4

## 3.4.4

* Fix Swift 6 compile error: add @unknown default to exhaustive switch on DiditSDK enums
* Update native iOS SDK to 3.2.11 (fix PDF file upload in questionnaire on iOS 26)
* Update native Android SDK to 3.4.4

## 3.4.3

* Update native Android SDK to 3.4.3 (Kyrgyz language support, new session step fields)
* Update native iOS SDK to 3.2.8 (fix SPM + Xcode 26 Archive signature failure)

## 3.4.2

* update native android sdk to 3.4.2
* fix document back upload loop when backend returns ocr_back on back side
* fix step transition freeze when same step type repeats
* fix questionnaire translations and file upload on samsung devices
* fix responsive navigation bar insets on samsung and other devices
* add configurable close/exit behavior (showCloseButton, showExitConfirmation, closeOnComplete)

## 3.4.1

* update readme with correct api references and integration naming

## 3.4.0

* update native android sdk to 3.4.0
* fix r8/proguard crashes in release builds (mediapipe, flogger, gson, retrofit)
* fix verification activity theme crash on android
* resolve native android sdk from remote github maven repository
* remove bundled aar from plugin package
* align ios swift bridge with native sdk api changes
* fix: remove invalid contactdetails, expecteddetails, and metadata parameters from workflow verification
* bump ios podspec to 3.4.0

## 3.3.4

* Add consumer ProGuard/R8 rules to prevent release build crashes
* Fix `java.lang.Class cannot be cast to java.lang.reflect.ParameterizedType` in release mode

## 3.3.3

* Fix backend-only step handling (AML, DATABASE_VALIDATION, IP_ANALYSIS) on Android
* Fix iOS SDK freeze on Continue button after KYC+AML flow
* Update native Android SDK to 3.3.3
* Update native iOS SDK to 3.2.3

## 3.3.2

* Fix camera permission handling for active liveness on Android
* Update native Android SDK to 3.3.2

## 3.3.1

* Fix Android 16KB page alignment issue for Android 15+ devices
* Update native Android SDK to 3.3.1 (MediaPipe 0.10.29, CameraX 1.4.2)
* Align Flutter SDK version with native Android SDK version

## 3.2.1

* Align with native SDK v3.2.1 for both iOS and Android
* Fix Swift 6 build error on iOS
* Fix Montenegrin (cnr) language code issue on Android

## 3.2.0

* Align with native SDK v3.2.0 for both iOS and Android
* Translation fixes (Uzbek escaping)
* Updated native dependencies: iOS DiditSDK 3.2.0, Android didit-sdk 3.2.0

## 0.1.0

* Initial release
* Wraps native DiditSDK for iOS (3.1.1) and Android (3.0.0)
* Session token and workflow ID verification methods
* Configuration options: language, font, logging
* Contact details and expected details for workflow sessions
* Full TypeScript-like sealed class result handling