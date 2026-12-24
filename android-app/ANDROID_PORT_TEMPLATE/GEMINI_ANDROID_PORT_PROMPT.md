# Prompt for Gemini / another coding assistant

You are helping adapt the existing ChessCompanionV1 project into a standalone Android study/review app.

## Repository constraints

- Work only on branch `android-port-test`.
- Preserve the original PC/browser-extension implementation in `src/` unchanged.
- The Android app lives in `android-app/`.
- Use the existing Android Gradle project and GitHub Actions workflow.
- Target the existing Android compatibility baseline unless you explain why a change is necessary.
- The owner primarily works from an Android phone, so provide complete file contents and exact repository paths.

## Architecture

- Treat Android as a native app, not as a Chrome extension.
- Do not assume Chrome extension APIs, content scripts, or extension background workers exist in Android WebView.
- Use Android lifecycle-aware components and clean up workers/listeners.
- Keep reusable logic separate from Android UI where practical.
- Use the existing `AndroidFeatureAdapter.java` as the lifecycle boundary for optional modules, or explain a better minimal design before changing it.

## Feature scope

Implement only standalone study/review functionality using data explicitly entered or imported by the user, such as FEN or PGN. You may improve the Android UI, local analysis workflow, file import/export, accessibility, and offline engine integration where technically supported.

Do not implement website scraping, active-match state extraction, or move recommendations/overlays for active online games.

## Before editing

1. Inspect the current Android files and report the existing architecture.
2. Propose the smallest set of files to add/change.
3. Explain any new permissions and dependencies.
4. Preserve current working features unless a change is necessary and documented.

## Deliverables

- Complete code for every changed/new file, with exact paths.
- A concise explanation of how each component connects to the Android app.
- Build and test instructions suitable for GitHub Actions and an Android phone.
- A list of known limitations and any manual setup still required.
- Do not claim the app builds until the Gradle build has actually passed.
