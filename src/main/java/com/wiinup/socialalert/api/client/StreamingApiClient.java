package com.wiinup.socialalert.api.client;

import com.wiinup.socialalert.api.status.StreamStatus;
import com.wiinup.socialalert.api.streamer.Streamer;

import java.util.List;

public interface StreamingApiClient {

    /**
     * Checks the live status of a single streamer.
     */
    StreamStatus getLiveStatus(Streamer streamer) throws Exception;

    /**
     * Checks the live status of multiple streamers.
     * Default implementation just iterates.
     */
    default void updateStatuses(List<Streamer> streamers) {
        for (Streamer s : streamers) {
            try {
                StreamStatus status = getLiveStatus(s);
                s.setLastKnownStatus(status);
            } catch (Exception e) {
                s.setLastKnownStatus(StreamStatus.UNKNOWN);
            }
        }
    }
}