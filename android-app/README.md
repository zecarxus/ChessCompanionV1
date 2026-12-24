# ChessCompanion Android test port

This is an isolated Android experiment. It is based on `android-port-scaffold`; the desktop extension files, manifests, package scripts, and desktop build workflow are retained unchanged.

## Android features in this test build
- Native Android workspace with a mobile-friendly layout.
- Manual FEN input, structural validation, and clipboard copy.
- Manual PGN input and clipboard copy.
- Open a manually supplied FEN in Lichess analysis in the user's browser.
- Floating overlay permission flow and draggable overlay shell.
- Local persistence of the last entered FEN and PGN.
- Android WebView/WASM/Worker compatibility probe retained from the scaffold.

## Preserved PC project
The complete original `src/` tree and browser-extension manifests remain present in this branch as reference source. They have not been rewritten or removed. Some desktop-specific behavior relies on browser extension APIs and a chess.com page content script, neither of which Android WebView provides directly.

## Deliberate Android scope
This Android test app does not inspect live chess websites, extract active game state, or display engine move recommendations during online games. It offers manual position/game study and platform compatibility testing instead. The original desktop source remains available for the owner's separate work.

## Build
GitHub Actions builds a debug APK when this branch is updated. Open `android-app/` as an Android Gradle project or run `gradle --no-daemon assembleDebug` from that directory.

## Branch safety
Work is isolated on `android-port-test`, created from `android-port-scaffold`. Nothing is merged into `master`. The test branch can be deleted after evaluation; the scaffold and original branch remain separate.
