package com.wiinup.socialalert.api.config;

import net.md_5.bungee.api.plugin.Plugin;

import java.util.List;
import java.util.Map;

public class MainConfigBungee extends ConfigManagerBungee implements MainConfig {
    private final Plugin plugin;

    public MainConfigBungee(Plugin plugin, String name, String path) {
        super(plugin, name, path);
        this.plugin = plugin;

        // Aggiungi header
        addHeader("  _________             .__       .__       _____  .__                 __   \n" +
                        " /   _____/ ____   ____ |__|____  |  |     /  _  \\ |  |   ____________/  |_ \n" +
                        " \\_____  \\ /  _ \\_/ ___\\|  \\__  \\ |  |    /  /_\\  \\|  | _/ __ \\_  __ \\   __\\\n" +
                        " /        (  <_> )  \\___|  |/ __ \\|  |__ /    |    \\  |_\\  ___/|  | \\/|  |  \n" +
                        "/_______  /\\____/ \\___  >__(____  /____/ \\____|__  /____/\\___  >__|   |__|  \n" +
                        "        \\/            \\/        \\/               \\/          \\/             \n\n" +
                plugin.getDescription().getName() + " by WiinUp. https://git.rewardsx.net/giovanni\n\n" +
                        "SocialAlert Configuration for BungeeCord\n" +
                        "This file contains all the necessary configurations for the SocialAlert plugin.\n" +
                        "Modify these values according to your needs.\n\n" +
                        "----- General Configuration -----\n" +
                        ConfigPath.DEBUG_PATH + ": Enable debug to diagnose any issues.\n" +
                        ConfigPath.ALERTS_CHECK_INTERVAL + ": Interval in minutes between checks for live streamers.\n" +
                        ConfigPath.ALERTS_CHECK_INTERVAL_IN_LIVE + ": Interval in minutes between checks for streamers already live.\n\n" +
                        "----- YouTube API Key -----\n" +
                        ConfigPath.YOUTUBE_API_KEY + ": Insert your YouTube API Key (Create one on Google Cloud Console and enable YouTube Data API v3 https://console.cloud.google.com/)\n" +
                        ConfigPath.YOUTUBE_COLOR + ": YouTube message color.\n\n" +
                        "----- Twitch Configuration -----\n" +
                        ConfigPath.TWITCH_CLIENT_ID + ": Insert your Twitch Client ID (https://dev.twitch.tv/console)\n" +
                        ConfigPath.TWITCH_CLIENT_SECRET + ": Insert your Twitch Client Secret (https://dev.twitch.tv/console)\n" +
                        ConfigPath.TWITCH_COLOR + ": Twitch message color.\n\n" +
                        "----- Server Name and Check Title -----\n" +
                        ConfigPath.SERVER_NAME + ": The name of your network or server.\n" +
                        ConfigPath.SERVER_NOTIFY_STREAM + ": Enable this if you want to notify players when the streamer includes the server name in their stream title.\n\n" +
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
                        "    notify: false\n" +
                        "    servers:\n" +
                        "    - lobby\n" +
                        "    - hub\n\n" +
                        "----- Message Configuration -----\n" +
                        "Customize the alert messages for live streamers.\n" +
                        "You can include placeholders like {streamer}, {platform}, and {link}.\n\n"
        );


        // Configurazione per il debug e gli avvisi
        addDefault(ConfigPath.DEBUG_PATH, false);
        addDefault(ConfigPath.ALERTS_ENABLED, true);
        addDefault(ConfigPath.ALERTS_CHECK_INTERVAL, 1);
        addDefault(ConfigPath.ALERTS_CHECK_INTERVAL_IN_LIVE, 15);

        // Spazio tra le categorie
        addDefault(ConfigPath.YOUTUBE_API_KEY, "YOUR_API_KEY_HERE");
        addDefault(ConfigPath.YOUTUBE_COLOR, "&c");

        // Spazio tra le categorie
        addDefault(ConfigPath.TWITCH_CLIENT_ID, "YOUR_CLIENT_ID_HERE");
        addDefault(ConfigPath.TWITCH_CLIENT_SECRET, "YOUR_CLIENT_SECRET_HERE");
        addDefault(ConfigPath.TWITCH_COLOR, "&d");

        addDefault(ConfigPath.SERVER_NAME, "exampleServer");
        addDefault(ConfigPath.SERVER_NOTIFY_STREAM, false);
        addDefault(ConfigPath.HELP_HEADER, "&eSocialAlert - &bAvailable commands:");
        // Help commands
        List<String> helpMessages = List.of(
                "",
                "&6/sa reload &7- Reloads the configuration file",
                "&6/sa list &7- Shows the list of streamers",
                "&6/sa add <platform> <name> <link> [channelId] &7- Adds a streamer",
                "&6/sa test <streamer_name> <platform> &7- Tests the message",
                "&6/sa remove <id> &7- Removes a streamer from the list"
        );
        addDefault(ConfigPath.HELP_COMMANDS_PATH, helpMessages);

        // Streamers Configuration
        Map<String, Object> defaultStreamers = Map.of(
                "1", Map.of(
                        "name", "streamer1",
                        "platform", "twitch",
                        "notify", true,
                        "servers", List.of("ALL")
                ),
                "2", Map.of(
                        "name", "streamer2",
                        "platform", "twitch",
                        "notify", false,
                        "servers", List.of("lobby", "hub")
                )
        );
        addDefault(ConfigPath.STREAMERS_PATH, defaultStreamers);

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
        addDefault(ConfigPath.MESSAGES_ONLINE, onlineMessage);
        addDefault(ConfigPath.MESSAGES_STILL_ONLINE, onlineStillMessage);
        addDefault(ConfigPath.MESSAGES_ERROR, "&cError checking %streamer%'s live status.");

    }


}
