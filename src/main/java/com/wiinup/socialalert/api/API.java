package com.wiinup.socialalert.api;

import com.wiinup.socialalert.api.client.StreamingApiClient;
import com.wiinup.socialalert.api.config.MainConfigSpigot;
import com.wiinup.socialalert.api.platform.PlatformAdapter;
import com.wiinup.socialalert.api.status.StreamStatus;
import com.wiinup.socialalert.api.streamer.Streamer;
import net.md_5.bungee.api.chat.TextComponent;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public interface API {
    List<Streamer> streamers = new ArrayList<>();
    String mainCommand = "socialalert", alias = "sa";
    List<TextComponent> getJustWentLiveMessages(Streamer streamer);
    List<TextComponent> getStillOnlineMessages(Streamer streamer);
    @NotNull List<TextComponent> processMessages(List<String> rawMessages, Streamer streamer);
    void broadcastToServers(Streamer streamer, List<TextComponent> messages);

    interface Configs {
        MainConfigSpigot getSpigotConfig();
    }

    default String getMainCommand(){
        return mainCommand;
    }

    default List<Streamer> getStreamers(){
        return streamers;
    }

    default String getAliasCommand(){
        return alias;
    }

    StreamingApiClient getApiClient();

    String getTwitchClientId();
    String getTwitchClientSecret();
    String getYoutubeApiKey();
    String getServerName();
    boolean isCheckTitleEnabled();

    PlatformAdapter getInstance();
}
