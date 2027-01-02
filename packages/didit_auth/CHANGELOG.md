## 0.1.5

The authentication package uses iOS 4.19.3 and Android 4.19.3 to match the verification packages at 4.19.3. The Dart API is unchanged.

## 0.1.4

The authentication package uses iOS 4.19.2 and Android 4.19.2 to match the verification packages at 4.19.2. The Dart API is unchanged.


## 0.1.3

The authentication package now uses iOS 4.19.0 and Android 4.19.0, matching the verification packages at 4.19.0.
The Dart API is unchanged.


## 0.1.2

The authentication package now uses iOS 4.18.2 and Android 4.18.1, matching the verification packages at 4.18.2.
The Dart API is unchanged.


## 0.1.1

Pins the native Didit SDK to 4.15.1 (`me.didit:didit-auth` and `DiditSDK/Auth`, or the `DiditAuth` Swift package product), so the package resolves in the same app as `didit_sdk` 4.15.1.
No Dart API changes.


## 0.1.0

First release of Didit Authentication for Flutter.

- Hosted sign-in and sign-up on your application's Didit page with PKCE (`signIn`).
- Passkeys: `signInWithPasskey` and `registerPasskey`.
- `currentSession` (cached for 30 seconds, `force` asks Didit now), `getToken` and `signOut`.
- `reauthenticate` asks the signed-in person to sign in again (`DiditReauthMethod.hosted` or `passkey`) and returns the new session; a different person signing in throws `step_up_user_mismatch`.
- Step-ups before sensitive actions: `stepUp` with `DiditPayoutStepUp`, `DiditBankStepUp` and `DiditContactStepUp`.
- One typed `DiditAuthException` with the stable `code` values of native DiditAuth, plus `status`, `fields` and `retryAfter`.
- Android and iOS, on native DiditAuth 4.15.0 (`me.didit:didit-auth` and `DiditSDK/Auth`, or the `DiditAuth` Swift package product).
