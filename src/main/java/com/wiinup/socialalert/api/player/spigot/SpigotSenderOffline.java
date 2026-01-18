package com.wiinup.socialalert.api.player.spigot;

import com.wiinup.socialalert.api.player.RPlayerOffline;
import lombok.Getter;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;

import java.util.UUID;

@Getter
public final class SpigotSenderOffline implements RPlayerOffline {

    private final OfflinePlayer handle;

    public SpigotSenderOffline(OfflinePlayer handle) {
        this.handle = handle;
    }

    @Override
    public boolean isPlayer() {
        return true;
    }

    @Override
    public Object getPlayer() {
        return handle.getPlayer();
    }

    /* ---------- identificazione ---------- */
    @Override
    public UUID getUniqueId() {
        return handle.getUniqueId();
    }

    @Override
    public String getPlayerName() {
        return handle.getName();               // "CONSOLE" per la console
    }

    @Override
    public void sendMessage(String msg) {

    }

    @Override
    public void sendMessage(TextComponent msg) {

    }

    @Override
    public void sendMessage(BaseComponent msg) {

    }

    @Override
    public String getServerName() {
        return "null";
    }

    @Override
    public void sendTitle(String title, String subtitle, int fadeIn, int stay, int fadeOut) {

    }

    @Override
    public void sendTitle(String title, String subtitle) {

    }

    @Override
    public void performCommand(String cmd) {

    }

    @Override
    public void closeInventory() {

    }

    @Override
    public void openInventory(Object inv) {

    }

    @Override
    public boolean hasPermission(String perm) {
        return false;
    }

    @Override
    public boolean isOnline() {
        return false;
    }

}
