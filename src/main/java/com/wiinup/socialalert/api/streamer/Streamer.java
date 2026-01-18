package com.wiinup.socialalert.api.streamer;

import com.wiinup.socialalert.api.platform.StreamingPlatform;
import com.wiinup.socialalert.api.status.StreamStatus;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Getter
public class Streamer {

    private final String name;
    @Getter
    private final boolean notify;
    @Getter
    private final List<String> servers;
    private final StreamingPlatform platform;
    private final String channelId;
    private final String url;
    @Setter
    @Getter
    private String title;
    @Setter
    @Getter
    private String game;
    @Setter
    @Getter
    private int viewers;
    @Getter
    @Setter
    private long lastStillOnlineReminder = 0;
    @Getter
    @Setter
    private long STILL_ONLINE_COOLDOWN = TimeUnit.MINUTES.toMillis(15); // 15 minutes

    @Setter
    private StreamStatus lastKnownStatus = StreamStatus.UNKNOWN;

    public Streamer(String name, StreamingPlatform platform, String channelId, String url,
                    boolean notify, List<String> servers) {
        this.name = name;
        this.platform = platform;
        this.channelId = channelId;
        this.url = url;
        this.notify = notify;
        this.servers = servers != null ? servers : new ArrayList<>();
    }

}
