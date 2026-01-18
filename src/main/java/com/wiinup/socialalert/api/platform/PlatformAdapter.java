package com.wiinup.socialalert.api.platform;


import com.wiinup.socialalert.api.config.MainConfig;
import com.wiinup.socialalert.api.player.RPlayer;

import java.util.List;

public interface PlatformAdapter {

    enum Type { SPIGOT, BUNGEECORD, VELOCITY }

    Type type();
    List<RPlayer> getOnlinePlayers();
    String getName();
    void info(String msg);
    void error(String msg);
    void severe(String msg);
    void reloadConfig();

    MainConfig getConfig();

    String getPluginVersion();
    java.nio.file.Path getDataPath();
    Object pluginInstance();
}


