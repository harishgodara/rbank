# R Bank

R Bank is a small Android banking app built with Kotlin and Jetpack Compose. 

---



## Architecture

The app uses **MVI (Model–View–Intent)** on top of a single activity, organised by feature.

```
Screen (Compose)  ──Intent──▶  ViewModel  ──calls──▶  Repository  ──▶  API / SharedPreferences
       ▲                            │
       └────────── State ───────────┘   
```

- **State** is one immutable data class per screen, such as `HomeState`. The screen only draws what the state says.
- **Intent** is something the user did, such as `LoadDashboard`, `Submit` or `Logout`.
- **Effect** is a one-time event, such as navigating after login. Effects are not part of the state, so they don't repeat on rotation.
- **`BaseViewModel`** handles the common plumbing for every screen: holding state, queueing intents, sending effects, and passing unexpected errors to the crash reporter.


## Libraries

| Library | Version | What it's for |
|---|---|---|
| Kotlin | 2.5.0 | Language |
| Jetpack Compose (BOM) | 2026.12.00 | All of the UI |
| Material 3 + Adaptive Navigation Suite | via BOM | Components and the bottom bar / side rail |
| AndroidX Lifecycle | 2.11.1 | ViewModels, lifecycle-aware state collection |
| AppCompat | 1.8.0 | In-app language switching on every Android version |
| Core SplashScreen | 1.2.0 | Same splash screen on every supported Android version |
| Hilt | 2.61 | Dependency injection |
| KSP | 2.3.15 | Code generation for Hilt |
| Retrofit | 3.0.0 | REST API calls |
| OkHttp + logging interceptor | 5.5.1 | HTTP client, request logging in debug builds |
| kotlinx.serialization | 1.13.0 | JSON parsing |
| Sentry Android + OkHttp | 8.68.0 | Crash, error and performance reporting |
| JUnit 4 | 4.13.2 | Unit tests |
| kotlinx-coroutines-test | 1.9.0 | Testing ViewModels that use coroutines |

All versions are kept in `gradle/libs.versions.toml`.

---

## Technical decisions

**MVI instead of plain MVVM.** One state object per screen makes the UI predictable. You can tell exactly what the screen shows from the state, which also makes ViewModels easy to test.

**Single activity, no Navigation library.** There are only four tabs and a login screen, so a simple enum and `rememberSaveable` are enough. Tab ViewModels are scoped to the activity, so switching tabs doesn't rebuild screens or call the API again.

**Hilt for every dependency.** Repositories are interfaces with an `Impl` class bound in `RepositoryModule`. ViewModels depend on the interfaces, so tests can pass in simple fakes instead of the real network or storage.

**One in-memory cache for the dashboard.** Home, Profile and the splash all share the same copy from `HomeRepository`. That avoids repeated API calls and keeps every screen in sync. Logout clears it so the next user never sees old data.

**Errors as string resources, not text.** ViewModels store an `@StringRes` id, for example "No internet connection", not a ready-made sentence. Messages then always appear in the user's current language.

**Masking by default.** Email and balances are masked on screen. Balances only show when the user taps the eye icon.

**Sentry behind a `CrashReporter` interface.** The rest of the app doesn't know Sentry exists. Before anything is sent, the app strips personal data: no user info, request bodies, headers, cookies, query strings or exception messages. Screenshots and session replay are off.

**In-app language with AppCompat.** `AppCompatDelegate.setApplicationLocales` changes the language for this app only. On Android 13 and later it also appears in the system's per-app language settings. The language list is generated from the `values-*` folders.

**System splash with a loading condition.** The splash stays up only while there's real work to do, and never longer than 2.5 seconds. If the network is slow, Home simply shows its own loading state.

**`ksp.incremental=false`.** Incremental KSP sometimes failed with a snapshot error after file changes. Turning it off makes builds slightly slower but reliable.

---

## Build and run

### What you need

- Android Studio, a version that supports Android Gradle Plugin 9.3
- JDK 17 or newer (Android Studio's bundled JDK works)
- Android SDK 37 installed
- An emulator or phone running Android 7.0 (API 24) or newer

### In Android Studio

1. Open the project folder.
2. Wait for Gradle sync to finish.
3. Pick a device and press **Run**.
4. Log in with `testuser` / `Password123`.

If the editor shows red "unresolved reference" errors after pulling changes, use **File → Sync Project with Gradle Files**. If that doesn't help, try **File → Invalidate Caches → Invalidate and Restart**.

### Turning on Sentry (optional)

Sentry stays off until you give it a DSN. Add it to `local.properties`, which is never committed:

```properties
sentry.dsn=https://<key>@<org>.ingest.sentry.io/<project>
sentry.debugEnabled=true
```

- Release builds report whenever a DSN is set.
- Debug builds only report when `sentry.debugEnabled=true`.
- On CI you can set the `SENTRY_DSN` environment variable instead.

### API

The app reads its dashboard from a mock endpoint on `https://dummyjson.com/`. The base URL is set in `app/build.gradle.kts` (`BASE_URL`) and the path in `core/network/ApiEndpoints.kt`.

---

## Testing

Unit tests live in `app/src/test`:

- **`HomeViewModelTest`**:
  - loading on start and the loading spinner;
  - error messages and Retry;
  - reusing data loaded during the splash;
  - showing and hiding balances.
- **`BalanceMaskingTest`**: masked balances for different currencies.
- **`LoginValidationTest`**: which username and password combinations are accepted.

The tests use small fakes in `app/src/test/.../testing/`, such as `FakeHomeRepository`, instead of the real network.

---

## Known limitations

- **Login is not real.** Only `testuser` / `Password123` works, and it's checked inside the app, not by a server.
- **The session is just a saved username.** No password or other credential is stored on the device; the username alone marks you as logged in until you log out. A real app would keep a server-issued session token instead, protected with the Android Keystore.
- **No offline storage.** The dashboard is kept in memory only. If Android closes the app, it's loaded again on the next launch, and with no internet Home shows an error.
- **Payments and Cards are empty placeholders.**
- **One mock API endpoint.** The data is static, and there's no refresh token, session expiry or pagination.
- **Only English and Hindi.** The Hindi text hasn't been reviewed by a native speaker or a compliance team.
- **Limited tests.** Only Home's ViewModel and a few helpers have unit tests. Login, Profile and Startup have no ViewModel tests, and there are no UI or instrumented tests.
- **Release builds aren't production-ready.** They aren't minified or obfuscated, there's no signing config, and Sentry mapping upload isn't set up. That upload would be needed once minification is on.
- **No deep links or back stack.** Navigation is simple tab switching. The back button closes the app from any tab.
- **Slightly slower builds** because incremental KSP is turned off.
