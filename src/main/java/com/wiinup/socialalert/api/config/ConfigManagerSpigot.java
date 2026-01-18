package com.wiinup.socialalert.api.config;

import lombok.Getter;
import lombok.Setter;
import net.md_5.bungee.config.Configuration;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.Plugin;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.stream.Collectors;

public class ConfigManagerSpigot implements MainConfig {

    /**
     * -- GETTER --
     *  Get yml instance
     */
    @Getter
    private YamlConfiguration yml;
    private File config;
    /**
     * -- SETTER --
     *  Change internal name.
     * -- GETTER --
     *  Get config name

     */
    @Getter
    @Setter
    private String name;
    /**
     * -- GETTER --
     *  Check if the config file was created for the first time
     *  Can be used to add default values
     */
    @Getter
    private boolean firstTime = false;

    /**
     * Create a new configuration file.
     *
     * @param plugin config owner.
     * @param name   config name. Do not include .yml in it.
     */
    public ConfigManagerSpigot(Plugin plugin, String name, String dir) {
        File d = new File(dir);

        if (!d.exists()) {
            if (!d.mkdirs()) {
                plugin.getLogger().log(Level.SEVERE, "Could not create " + d.getPath());
                return;
            }
        }

        config = new File(dir, name + ".yml");
        if (!config.exists()) {
            firstTime = true;
            plugin.getLogger().log(Level.INFO, "Creating " + config.getPath());
            try {
                if (!config.createNewFile()) {
                    plugin.getLogger().log(Level.SEVERE, "Could not create " + config.getPath());
                    return;
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        yml = YamlConfiguration.loadConfiguration(config);
        yml.options().copyDefaults(true);
        this.name = name;
    }

    /**
     * Reload configuration.
     */
    @Override
    public void reload() {
        yml = YamlConfiguration.loadConfiguration(config);
    }



    /**
     * Set data to config
     */
    @Override
    public void set(String path, Object value) {
        yml.set(path, value);
        save();
    }

    /**
     * Save config changes to file
     */
    @Override
    public void save() {
        try {
            yml.save(config);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Get list of strings at given path
     *
     * @return a list of string with colors translated
     */
    public List<String> getList(String path) {
        return yml.getStringList(path).stream().map(s -> s.replace("&", "§")).collect(Collectors.toList());
    }

    /**
     * Get boolean at given path
     */
    @Override
    public boolean getBoolean(String path) {
        return yml.getBoolean(path);
    }

    @Override
    public List<String> getStringList(String path) {
        return yml.getStringList(path);
    }

    /**
     * Get Integer at given path
     */
    @Override
    public int getInt(String path) {
        return yml.getInt(path);
    }
    @Override
    public int getInt(String path, int def) {
        return yml.getInt(path, def);
    }

    public double getDouble(String path) {
        return yml.getDouble(path);
    }


    /**
     * Get string at given path
     */
    @Override
    public String getString(String path) {
        return yml.getString(path);
    }
    @Override
    public String getString(String path, String def) {
        return yml.getString(path, def);
    }

    @Override
    public boolean isConfigurationSection(String path) {
        return yml.isConfigurationSection(path);
    }


    @Override
    public void load() {
        yml = YamlConfiguration.loadConfiguration(config);
    }
}
