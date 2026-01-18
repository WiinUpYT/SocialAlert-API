package com.wiinup.socialalert.api.util;

import com.wiinup.socialalert.api.API;
import com.wiinup.socialalert.api.config.ConfigPath;
import com.wiinup.socialalert.api.platform.PlatformAdapter;
import lombok.Getter;
import lombok.Setter;

import java.util.logging.Logger;

public class Debug {
    private static PlatformType PLATFORM;
    public Debug(){
        debugEnabled = api.getInstance().getConfig().getBoolean(ConfigPath.DEBUG_PATH);
        PLATFORM = detectPlatform();
    }

    private static final String RESET = "\u001B[0m";
    private static final String CYAN  = "\u001B[36m";
    private static final String YELLOW= "\u001B[33m";
    private static final String RED   = "\u001B[31m";

    private static final Logger logger = Logger.getLogger("SocialAlert");

    /**
     * -- SETTER --
     *  Enables or disables debug logging
     * -- GETTER --
     *  Checks if debug is enabled

     */
    @Getter
    @Setter
    private static boolean debugEnabled = false;

    @Setter
    @Getter
    private static API api;

    /**
     * Platform detection enum
     */
    public enum PlatformType {
        SPIGOT("Spigot"),
        BUNGEECORD("BungeeCord"),
        UNKNOWN("Unknown");

        private final String name;

        PlatformType(String name) {
            this.name = name;
        }

        public String getDisplayName() {
            return name;
        }
    }

    /**
     * Detects the platform by checking available classes
     */
    private static PlatformType detectPlatform() {
        assert api != null;
        switch (api.getInstance().type()){
            case SPIGOT:
                return PlatformType.SPIGOT;
            case BUNGEECORD:
                return PlatformType.BUNGEECORD;
        }
        return null;
    }

    /**
     * Gets the detected platform
     */
    public static PlatformType getPlatform() {
        return PLATFORM;
    }

    private static final boolean ANSI =
            !"false".equalsIgnoreCase(System.getProperty("terminal.ansi", "true")); // Paper consiglia questa property [web:51]

    private static String color(String c) { return ANSI ? c : ""; }
    private static String reset() { return ANSI ? RESET : ""; }


    /**
     * Logs an info message with platform prefix
     */
    public static void info(String message) {
        if (!debugEnabled) return;
        logger.info(color(CYAN) + "[DEBUG] " + "[" + PLATFORM.getDisplayName() + "] " + reset() + message);
    }

    public static void warn(String message) {
        if (!debugEnabled) return;
        logger.warning(color(YELLOW) + "[DEBUG] " + "[" + PLATFORM.getDisplayName() + "] " + reset() + message);
    }

    public static void error(String message) {
        if (!debugEnabled) return;
        logger.severe(color(RED) + "[DEBUG] " + "[" + PLATFORM.getDisplayName() + "] " + reset() + message);
    }

    /**
     * Logs an error message with exception
     */
    public static void error(String message, Throwable throwable) {
        if (debugEnabled) {
            logger.severe(color(RED) + "[DEBUG] " + "[" + PLATFORM.getDisplayName() + "] " + reset() + message);
            if (throwable != null) {
                throwable.printStackTrace();
            }
        }
    }

}
