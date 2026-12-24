package com.zecarxus.chesscompanion.live;

import android.content.Context;

/**
 * Lifecycle boundary for optional real-time study-room features.
 *
 * Implementations should communicate with an authorized study-session
 * backend and work only with positions or records explicitly submitted
 * by participants.
 */
public interface LiveSessionAdapter {
    void initialize(Context appContext);

    void createRoom(String displayName);

    void joinRoom(String roomCode, String displayName);

    void submitStudyPosition(String fenOrPgn);

    void sendChatMessage(String message);

    void leaveRoom();

    String getConnectionState();

    void shutdown();
}
