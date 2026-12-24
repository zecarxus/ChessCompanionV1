# Android test port status

Branch: `android-port-test` (based on `android-port-scaffold`).

## Included
- Android native FEN/PGN study workspace.
- Manual FEN structural validation.
- FEN and PGN clipboard actions.
- External Lichess analysis launch for a manually entered FEN.
- Local persistence of entered FEN/PGN.
- Existing floating overlay shell and WebView capability probe.
- Original desktop extension source and manifests retained unchanged for reference.

## Not yet ported
- Full desktop popup parity.
- Local Stockfish engine runtime and engine settings.
- Desktop extension messaging and automatic host-page integration.

Android WebView is not a Chrome extension host. This branch deliberately does not inspect active online games or provide engine move recommendations during online play. Build and device-test the supported Android workspace first.
