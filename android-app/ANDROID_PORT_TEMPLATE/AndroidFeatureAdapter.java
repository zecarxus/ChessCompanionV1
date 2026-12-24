package com.zecarxus.chesscompanion.template;

import android.content.Context;

/**
 * Neutral extension point for Android-only features.
 *
 * Keep feature logic behind this small lifecycle boundary. Implementations
 * should use user-provided study/review data and must not depend on browser
 * extension APIs or inspect active online matches.
 */
public interface AndroidFeatureAdapter {
    /**
     * Initialize the feature with the application context.
     * Implementations should avoid retaining an Activity reference.
     */
    void initialize(Context appContext);

    /**
     * Called when the host screen becomes active.
     */
    void onHostStarted();

    /**
     * Called when the host screen is no longer active.
     */
    void onHostStopped();

    /**
     * Release resources, listeners, workers, and callbacks.
     */
    void shutdown();

    /**
     * Short human-readable state for the host UI or diagnostic screen.
     */
    String getStatus();
}
