# Gemini prompt: implement Android live study features

You are working on the Android port of ChessCompanionV1.

Repository: zecarxus/ChessCompanionV1
Branch: android-port-test
Android project: android-app/

## Goal

Implement real-time collaboration features for a standalone chess study/review app. Start by inspecting the current branch and Android app. Preserve the existing offline FEN/PGN workflow.

## Requested features

1. Study rooms: create/join by room code or link; show participant presence.
2. Shared study positions: participants explicitly submit FEN/PGN; everyone in the room can view the submitted material.
3. Room chat: text messages with author and timestamp.
4. Connection handling: connecting, connected, reconnecting, offline, and error states.
5. Clean lifecycle: leaving a room or closing the app releases listeners and resources.

## Constraints

- Make changes only on android-port-test.
- Preserve all original desktop extension files in src/ unchanged.
- Do not assume Chrome extension APIs, content scripts, or extension background workers exist in Android.
- Use only positions and records explicitly entered, imported, or submitted by study-room participants.
- Do not extract active-match state from third-party chess websites or build move recommendations/overlays for active online matches.
- Do not add permissions, SDKs, backend services, or paid dependencies without explaining why they are needed.
- Never put server secrets or private API keys in the Android client.
- Keep the current app buildable after each small implementation batch.

## Workflow

1. Inspect the current Android files, Gradle setup, manifest, and existing UI.
2. Report the architecture and identify what can be reused.
3. Propose the smallest file-change plan.
4. Explain backend/service requirements and any permissions before implementation.
5. Implement in small batches, returning complete files and exact paths.
6. Run the Gradle build and report the actual result; do not claim success without a passing build.
7. Provide phone-friendly test steps.

Use LiveSessionAdapter.java as an optional interface boundary, but improve it if the current architecture calls for a better design. Keep the module isolated and document every integration point.
