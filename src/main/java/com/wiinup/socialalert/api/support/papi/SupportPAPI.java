package com.wiinup.socialalert.api.support.papi;

import com.wiinup.socialalert.api.player.RPlayer;
import lombok.Getter;
import lombok.Setter;
import me.clip.placeholderapi.PlaceholderAPI;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;

import java.util.List;

public class SupportPAPI {

    @Getter
    @Setter
    private static supp supportPAPI = new noPAPI();

    public interface supp {
        String replace(RPlayer p, String s);
        BaseComponent replaceComponent(RPlayer p, net.md_5.bungee.api.chat.TextComponent s);

        List<String> replace(RPlayer p, List<String> strings);
    }

    public static class noPAPI implements supp {

        @Override
        public String replace(RPlayer p, String s) {
            return s;
        }

        @Override
        public BaseComponent replaceComponent(RPlayer p, net.md_5.bungee.api.chat.TextComponent s) {
            // Simple fallback: convert to String and return (PAPI can't process TextComponent anyway)
            return s;
        }


        @Override
        public List<String> replace(RPlayer p, List<String> strings) {
            return strings;
        }
    }

    public static class withPAPI implements supp {

        @Override
        public String replace(RPlayer p, String s) {
            OfflinePlayer RPlayer = getPlayer(p);
            return PlaceholderAPI.setPlaceholders(RPlayer, s);
        }

        @Override
        public BaseComponent replaceComponent(RPlayer p, net.md_5.bungee.api.chat.TextComponent s) {
            OfflinePlayer RPlayer = getPlayer(p);

            String plainText = s.toPlainText();
            String papiText = PlaceholderAPI.setPlaceholders(RPlayer, plainText);
            TextComponent newComponent = new TextComponent(papiText);
            // Copy original click/hover events if they exist
            if (s.getClickEvent() != null) {
                newComponent.setClickEvent(s.getClickEvent());
            }
            if (s.getHoverEvent() != null) {
                newComponent.setHoverEvent(s.getHoverEvent());
            }

            return newComponent;
        }


        @Override
        public List<String> replace(RPlayer p, List<String> strings) {
            OfflinePlayer RPlayer = getPlayer(p);
            return PlaceholderAPI.setPlaceholders(RPlayer, strings);
        }
    }

    public static OfflinePlayer getPlayer(RPlayer p){
        return Bukkit.getOfflinePlayer(p.getUniqueId());
    }

}
