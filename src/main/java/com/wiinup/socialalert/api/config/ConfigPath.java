package com.wiinup.socialalert.api.config;

public class ConfigPath {

    /* bungee instance */
    public static final String BUNGEE_PATH = "bungee";

    /* alerts path */
    public static final String ALERTS_PATH = "alerts";
    public static final String ALERTS_ENABLED = ALERTS_PATH + ".enabled";
    public static final String ALERTS_CHECK_INTERVAL = ALERTS_PATH + ".check-interval";
    public static final String ALERTS_CHECK_INTERVAL_IN_LIVE = ALERTS_PATH + ".check-interval-in-live";

    /* twitch path*/
    public static final String TWITCH_PATH = "twitch";
    public static final String TWITCH_CLIENT_ID = TWITCH_PATH + ".client-id";
    public static final String TWITCH_CLIENT_SECRET = TWITCH_PATH + ".client-secret";
    public static final String TWITCH_COLOR = TWITCH_PATH + ".color";

    /* server name */
    public static final String SERVER_PATH = "server";
    public static final String SERVER_NAME = SERVER_PATH + ".name";
    public static final String SERVER_NOTIFY_STREAM = SERVER_PATH + ".check_stream_title_equals_server_name";

    /* youtube path */
    public static final String YOUTUBE_PATH = "youtube";
    public static final String YOUTUBE_API_KEY = YOUTUBE_PATH + ".api_key";
    public static final String YOUTUBE_COLOR = YOUTUBE_PATH + ".color";

    /* streamers path */
    public static final String STREAMERS_PATH = "streamers";
    public static final String STREAMER_NAME = "name";
    public static final String STREAMER_PLATFORM = "platform";
    public static final String STREAMER_LINK = "link";
    public static final String STREAMER_NOTIFY = "notify";
    public static final String STREAMER_CHANNEL_ID = "channelId";
    public static final String STREAMER_SERVERS = "servers";

    /* help command path */
    public static final String HELP_PATH = "help";
    public static final String HELP_COMMANDS_PATH = HELP_PATH + ".commands";
    public static final String HELP_HEADER = HELP_PATH + ".header";

    /* messages path */

    public static final String MESSAGES_PATH = "messages";
    public static final String MESSAGES_ONLINE = MESSAGES_PATH + ".online";
    public static final String MESSAGES_STILL_ONLINE = MESSAGES_PATH + ".still-online";
    public static final String MESSAGES_ERROR = MESSAGES_PATH + ".error";

    /* debug path */
    public static final String DEBUG_PATH = "debug";

}

