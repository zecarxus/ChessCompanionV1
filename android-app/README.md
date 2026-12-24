# ChessCompanion Android shell

This is an additive Android project under `android-app/`. It does not alter the browser-extension source, manifests, package scripts, or existing build workflow.

## Included in this first scaffold
- Native Android Activity with a local WebView capability check.
- WebAssembly compile and Web Worker API detection in Android System WebView.
- Explicit, user-granted Android floating-window permission.
- A draggable, dismissible-by-stopping floating panel.
- No website navigation, page scraping, game-state extraction, remote script loading, engine startup, or live-game move recommendations.

## Architecture findings from the existing extension
The desktop project injects its panel from `src/popup.ts`, reads the host page in `src/content.ts`, starts a Worker in `src/engine.ts`, and relies on extension messaging in `src/background.ts`. Android WebView does not provide the Chrome extension APIs or content-script lifecycle. This scaffold isolates the Android host and tests WebView runtime support without rewriting those files.

## Build
Open this directory as an Android Gradle project in Android Studio, or run:
`gradle --no-daemon assembleDebug`

The GitHub Actions workflow at `.github/workflows/android-app.yml` builds a debug APK and uploads it as an artifact.

## Next engineering steps
1. Run the WebView capability check on target Android devices.
2. Port the panel's visual layout and settings storage to native Android UI.
3. Evaluate WASM worker packaging and memory/thread constraints using a benign test module.
4. Keep Android-specific code isolated from the browser extension until a reviewed integration boundary is established.

The floating panel is currently a draggable shell, not an engine control panel.
