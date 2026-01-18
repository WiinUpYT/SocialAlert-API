package com.wiinup.socialalert.api.config;

import java.util.List;

public interface MainConfig {

    void load();
    void reload();

    void save();

    void set(String path, Object value);

    String getString(String path);
    String getString(String path, String def);

    boolean isConfigurationSection(String path);

    int getInt(String path);
    int getInt(String path, int def);

    boolean getBoolean(String path);

    List<String> getStringList(String path);
}
