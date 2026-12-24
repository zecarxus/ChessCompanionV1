# Live Features Specification

## Goal

Add optional real-time collaboration to the standalone Android study/review app without breaking the existing offline FEN/PGN workspace.

## Feature modules

### 1. Study room
- Create or join a room using a shareable room code or link.
- Show participant names and connection status.
- Allow the host to close the room.
- Handle invalid, expired, or full rooms gracefully.

### 2. Shared study position
- A participant can explicitly submit a FEN or PGN to the room.
- Other participants can view the submitted position and its history.
- Make the source and latest update time visible.
- Do not read positions from an active third-party chess website.

### 3. Room chat
- Text chat scoped to the study room.
- Show message author and timestamp.
- Handle reconnects and avoid silently duplicating messages.
- Include basic input validation and sensible message-size limits.

### 4. Session state
- Show connection state: connecting, connected, reconnecting, offline, or error.
- Keep local unsent changes safe during temporary network loss.
- Clean up listeners and background work when leaving a room.

## Technical requirements

- Inspect the existing Gradle configuration and Android SDK targets first.
- Prefer a small, maintainable networking layer.
- Do not put credentials, private API keys, or service secrets in the Android app.
- Explain any backend, database, authentication, or billing requirements before adding them.
- Use lifecycle-aware components and avoid retaining Activity instances.
- Add tests for parsing, state transitions, and reconnect behavior where practical.
- Preserve the existing manual FEN/PGN features and floating overlay unless a change is justified.

## Acceptance checklist

- [ ] Existing app still builds.
- [ ] Offline FEN/PGN workflow still works.
- [ ] A user can create or join a study room.
- [ ] Participants see shared, explicitly submitted positions.
- [ ] Room chat works and handles reconnects.
- [ ] Leaving a room releases listeners and resources.
- [ ] Required permissions and external services are documented.
- [ ] No active-match website extraction or move-advice overlay is included.
