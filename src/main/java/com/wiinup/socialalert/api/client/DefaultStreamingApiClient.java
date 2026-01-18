package com.wiinup.socialalert.api.client;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.wiinup.socialalert.api.config.ConfigPath;
import com.wiinup.socialalert.api.platform.PlatformAdapter;
import com.wiinup.socialalert.api.platform.StreamingPlatform;
import com.wiinup.socialalert.api.status.StreamStatus;
import com.wiinup.socialalert.api.streamer.Streamer;
import com.wiinup.socialalert.api.util.Debug;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Instant;

public class DefaultStreamingApiClient implements StreamingApiClient {

    private final HttpClient httpClient = HttpClient.newHttpClient();
    private final Gson gson = new Gson();

    private final String twitchClientId;
    private final String twitchClientSecret;
    private volatile String twitchAccessToken;
    private volatile long twitchTokenExpiry = 0;

    private final String youtubeApiKey;
    private final PlatformAdapter adapter;

    public DefaultStreamingApiClient(String twitchClientId, String twitchClientSecret, String youtubeApiKey, PlatformAdapter adapter) {
        this.twitchClientId = twitchClientId;
        this.twitchClientSecret = twitchClientSecret;
        this.youtubeApiKey = youtubeApiKey;
        this.twitchAccessToken = null;
        this.adapter = adapter;
        fetchTwitchToken(); // Initial token fetch
    }

    @Override
    public StreamStatus getLiveStatus(Streamer streamer) throws Exception {
        Debug.info("Checking live status for " + streamer.getName() + " (" + streamer.getPlatform() + "/" + streamer.getChannelId() + ")");

        if (streamer.getPlatform() == StreamingPlatform.TWITCH) {
            ensureTwitchTokenValid();
            return checkTwitch(streamer);
        } else if (streamer.getPlatform() == StreamingPlatform.YOUTUBE) {
            return checkYouTube(streamer);
        }
        Debug.warn("Unknown platform for " + streamer.getName() + ": " + streamer.getPlatform());
        return StreamStatus.UNKNOWN;
    }

    private synchronized void ensureTwitchTokenValid() {
        long currentTime = Instant.now().getEpochSecond();
        boolean needsRefresh = twitchAccessToken == null || currentTime >= twitchTokenExpiry - 60;

        Debug.info("Twitch token check: needsRefresh=" + needsRefresh +
                ", expiry=" + twitchTokenExpiry + ", current=" + currentTime);

        if (needsRefresh) {
            fetchTwitchToken();
        }
    }

    private synchronized void fetchTwitchToken() {
        Debug.info("Fetching new Twitch token...");
        try {
            String body = "client_id=" + twitchClientId +
                    "&client_secret=" + twitchClientSecret +
                    "&grant_type=client_credentials";

            Debug.info("Token request body length: " + body.length());

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://id.twitch.tv/oauth2/token"))
                    .header("Content-Type", "application/x-www-form-urlencoded")
                    .POST(HttpRequest.BodyPublishers.ofString(body))
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            Debug.info("Token response: status=" + response.statusCode() + ", body length=" + response.body().length());

            if (response.statusCode() == 200) {
                JsonObject json = gson.fromJson(response.body(), JsonObject.class);
                this.twitchAccessToken = json.get("access_token").getAsString();
                long expiresIn = json.get("expires_in").getAsLong();
                this.twitchTokenExpiry = Instant.now().getEpochSecond() + expiresIn;
                Debug.info("New Twitch token fetched, expires in: " + expiresIn + "s");
            } else if(response.statusCode() == 400) {
                adapter.severe("Failed to fetch Twitch token: 400");
                adapter.severe("Check your config.yml to ensure that you have set " + ConfigPath.TWITCH_CLIENT_ID
                        + " and " + ConfigPath.TWITCH_CLIENT_SECRET + " OR "
                        + ConfigPath.YOUTUBE_API_KEY + " correctly!");
            } else {
                Debug.error("Token fetch failed with status: " + response.statusCode());
                throw new RuntimeException("Failed to fetch Twitch token: " + response.statusCode());
            }
        } catch (Exception e) {
            Debug.error("Token fetch exception:", e);
            throw new RuntimeException("Token fetch failed", e);
        }
    }

    private StreamStatus checkTwitch(Streamer streamer) throws Exception {
        String loginName = streamer.getName();
        String url = "https://api.twitch.tv/helix/streams?user_login=" + loginName;
        Debug.info("Twitch API call: " + url);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Client-Id", twitchClientId)
                .header("Authorization", "Bearer " + twitchAccessToken)
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        Debug.info("Twitch response: status=" + response.statusCode() + ", body=" +
                response.body().substring(0, Math.min(200, response.body().length())) + "...");

        JsonObject json = gson.fromJson(response.body(), JsonObject.class);
        JsonArray dataArray = json.getAsJsonArray("data");

        boolean isLive = dataArray != null && dataArray.size() > 0;

        if (isLive && dataArray.size() > 0) {
            JsonObject firstStream = dataArray.get(0).getAsJsonObject();

            // Title (required)
            String title = firstStream.get("title").getAsString();
            streamer.setTitle(title);

            // Game/Category
            String gameName = firstStream.get("game_name").getAsString();
            streamer.setGame(gameName);

            // Viewer count
            int viewers = firstStream.get("viewer_count").getAsInt();
            streamer.setViewers(viewers);

            Debug.info("🎮 Game: " + gameName + " | 👁️ Viewers: " + viewers);
        } else {
            // Clear title when offline
            streamer.setTitle(null);
            Debug.info("💤 " + loginName + " OFFLINE");
        }

        Debug.info("Twitch final result for " + loginName + ": " + (isLive ? "ONLINE" : "OFFLINE"));
        return isLive ? StreamStatus.ONLINE : StreamStatus.OFFLINE;
    }



    private StreamStatus checkYouTube(Streamer streamer) throws Exception {
        String channelId = streamer.getChannelId();
        String url = "https://www.googleapis.com/youtube/v3/search?part=snippet&channelId="
                + channelId + "&eventType=live&type=video&key=" + youtubeApiKey;

        Debug.info("YouTube API call: " + url.substring(0, 100) + "...");

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        Debug.info("YouTube response: status=" + response.statusCode() +
                ", body preview: " + response.body().substring(0, Math.min(200, response.body().length())) + "...");

        JsonObject json = gson.fromJson(response.body(), JsonObject.class);
        JsonArray itemsArray = json.getAsJsonArray("items");

        boolean isLive = itemsArray != null && itemsArray.size() > 0;

        if (isLive && itemsArray.size() > 0) {
            // ✅ Extract title from first live video
            JsonObject firstItem = itemsArray.get(0).getAsJsonObject();
            JsonObject snippet = firstItem.getAsJsonObject("snippet");
            String title = snippet.get("title").getAsString();

            // Save to streamer (pass streamer reference)
            streamer.setTitle(title); // Update caller method

            Debug.info("📺 YouTube LIVE - Title: '" + title + "'");
            Debug.info("🎥 Video ID: " + firstItem.get("id").getAsJsonObject().get("videoId").getAsString());

        } else {
            // Clear title when offline
            // streamer.setTitle(null);
            Debug.info("💤 YouTube channel OFFLINE");
        }

        Debug.info("YouTube result for channel " + channelId + ": " + (isLive ? "ONLINE" : "OFFLINE"));
        return isLive ? StreamStatus.ONLINE : StreamStatus.OFFLINE;
    }

}
