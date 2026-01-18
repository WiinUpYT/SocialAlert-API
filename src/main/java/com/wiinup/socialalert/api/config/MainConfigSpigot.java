package com.wiinup.socialalert.api.config;

import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.Plugin;

import java.util.List;
import java.util.Map;

public class MainConfigSpigot extends ConfigManagerSpigot {
    private final Plugin plugin;

    public MainConfigSpigot(Plugin plugin, String name, String path) {
        super(plugin, name, path);
        this.plugin = plugin;
        YamlConfiguration yml = getYml();
        // Aggiungi header
        yml.options().header("  _________             .__       .__       _____  .__                 __   \n" +
                " /   _____/ ____   ____ |__|____  |  |     /  _  \\ |  |   ____________/  |_ \n" +
                " \\_____  \\ /  _ \\_/ ___\\|  \\__  \\ |  |    /  /_\\  \\|  | _/ __ \\_  __ \\   __\\\n" +
                " /        (  <_> )  \\___|  |/ __ \\|  |__ /    |    \\  |_\\  ___/|  | \\/|  |  \n" +
                "/_______  /\\____/ \\___  >__(____  /____/ \\____|__  /____/\\___  >__|   |__|  \n" +
                "        \\/            \\/        \\/               \\/          \\/             \n\n" +
                plugin.getDescription().getName() + " by WiinUp. https://git.rewardsx.net/giovanni\n\n" +
                        "SocialAlert Configuration for Spigot\n" +
                        "This file contains all the necessary configurations for the SocialAlert plugin.\n" +
                        "Modify these values according to your needs.\n\n" +
                        "----- General Configuration -----\n" +
                        ConfigPath.BUNGEE_PATH + ": If the server is BungeeCord, set this to true.\n" +
                        ConfigPath.DEBUG_PATH + ": Enable debug to diagnose any issues.\n" +
                        ConfigPath.ALERTS_CHECK_INTERVAL + ": Interval in minutes between checks for live streamers.\n" +
                        ConfigPath.ALERTS_CHECK_INTERVAL_IN_LIVE + ": Interval in minutes between checks for live streamers already in live.\n\n" +
                        "----- YouTube API Key -----\n" +
                        ConfigPath.YOUTUBE_API_KEY + ": Insert your YouTube API Key (Create one on Google Cloud Console and Enable YouTube Data API v3 https://console.cloud.google.com/)\n" +
                        ConfigPath.YOUTUBE_COLOR + ": YouTube Color\n\n" +
                        "----- Twitch Configuration -----\n" +
                        ConfigPath.TWITCH_CLIENT_ID + ": Insert you Twitch Client ID (https://dev.twitch.tv/console)\n" +
                        ConfigPath.TWITCH_CLIENT_SECRET + ": Insert your Twitch Client Secret (https://dev.twitch.tv/console)\n" +
                        ConfigPath.TWITCH_COLOR + ": Twitch Color\n\n" +
                        "----- Server Name and Check Title -----\n" +
                        ConfigPath.SERVER_NAME + ": The Name of The Server\n" +
                        ConfigPath.SERVER_NOTIFY_STREAM + ": Enable this if you want to notify players that if the streamer has on his title the name of the server you put above\n\n" +
                        "----- Streamer Configuration -----\n" +
                        "Add the streamers you want to monitor here. Each streamer has a name, platform, and other parameters.\n" +
                        "You can specify which servers to send alerts for each streamer.\n\n" +
                        "streamers:\n" +
                        "  '1':\n" +
                        "    name: streamer1\n" +
                        "    platform: twitch\n" +
                        "    link: https://www.twitch.tv/streamer1\n" +
                        "    notify: true\n" +
                        "    servers:\n" +
                        "    - ALL\n" +
                        "  '2':\n" +
                        "    name: streamer2\n" +
                        "    platform: twitch\n" +
                        "    link: https://www.twitch.tv/streamer2\n" +
                        "    notify: true\n" +
                        "    servers:\n" +
                        "    - lobby\n" +
                        "    - survival\n\n" +
                        "----- Message Configuration -----\n" +
                        "Customize the alert messages for live streamers.\n" +
                        "You can include placeholders like {streamer}, {platform}, and {link}.\n\n"
        );


        // é bungee instance?
        //yml.addDefault(ConfigPath.BUNGEE_PATH, false);

        // Configurazione per il debug e gli avvisi
        yml.addDefault(ConfigPath.DEBUG_PATH, false);
        yml.addDefault(ConfigPath.ALERTS_ENABLED, true);
        yml.addDefault(ConfigPath.ALERTS_CHECK_INTERVAL, 1);
        yml.addDefault(ConfigPath.ALERTS_CHECK_INTERVAL, 15);

        // Spazio tra le categorie
        yml.addDefault(ConfigPath.YOUTUBE_API_KEY, "YOUR_API_KEY_HERE");
        yml.addDefault(ConfigPath.YOUTUBE_COLOR, "&c");

        // Spazio tra le categorie
        yml.addDefault(ConfigPath.TWITCH_CLIENT_ID, "YOUR_CLIENT_ID_HERE");
        yml.addDefault(ConfigPath.TWITCH_CLIENT_SECRET, "YOUR_CLIENT_SECRET_HERE");
        yml.addDefault(ConfigPath.TWITCH_COLOR, "&d");

        yml.addDefault(ConfigPath.SERVER_NAME, "exampleServer");
        yml.addDefault(ConfigPath.SERVER_NOTIFY_STREAM, false);
        yml.addDefault(ConfigPath.HELP_HEADER, "&eSocialAlert - &bAvailable commands:");
        // Help commands
        List<String> helpMessages = List.of(
                "",
                "&6/sa reload &7- Reloads the configuration file",
                "&6/sa list &7- Shows the list of streamers",
                "&6/sa add <platform> <name> <link> [channelId] &7- Adds a streamer",
                "&6/sa test <streamer_name> <platform> &7- Tests the message",
                "&6/sa remove <id> &7- Removes a streamer from the list"
        );
        yml.addDefault(ConfigPath.HELP_COMMANDS_PATH, helpMessages);

        // Streamers Configuration
        Map<String, Object> defaultStreamers = Map.of(
                "1", Map.of(
                        "name", "streamer1",
                        "platform", "twitch",
                        "notify", true
                        //"servers", List.of("ALL")
                ),
                "2", Map.of(
                        "name", "streamer2",
                        "platform", "twitch",
                        "notify", false
                        //"servers", List.of("lobby", "hub")
                )
        );
        yml.addDefault(ConfigPath.STREAMERS_PATH, defaultStreamers);

        // Alert messages
        List<String> onlineMessage = List.of(
                "&r",
                "&rOur streamer {colorPlatform}{streamer} just went",
                "&rlive on {colorPlatform}{platform}! 🎮",
                "&rDon't miss the chance to join!",
                "&r<click:open_url:{link}>Click here to watch the live",
                "&rand join the fun!",
                "&r",
                "&r{colorPlatform}&l| &fWatch the live on: {colorPlatform}<click:open_url:{link}>{link}",
                "&r"
        );

        List<String> onlineStillMessage = List.of(
                "&r",
                "&rOur streamer {colorPlatform}{streamer} is still",
                "&rlive on {colorPlatform}{platform}! 🎮",
                "&rDon't miss the chance to join!",
                "&r<click:open_url:{link}>Click here to watch the live",
                "&rand join the fun!",
                "&r",
                "&r{colorPlatform}&l| &fWatch the live on: {colorPlatform}<click:open_url:{link}>{link}",
                "&r"
        );
        yml.addDefault(ConfigPath.MESSAGES_ONLINE, onlineMessage);
        yml.addDefault(ConfigPath.MESSAGES_STILL_ONLINE, onlineStillMessage);
        yml.addDefault(ConfigPath.MESSAGES_ERROR, "&cError checking %streamer%'s live status.");

        save();
    }


}
