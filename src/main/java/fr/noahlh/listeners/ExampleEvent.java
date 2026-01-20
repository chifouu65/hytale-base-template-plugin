package fr.noahlh.listeners;

import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.event.events.player.PlayerReadyEvent;
import com.hypixel.hytale.server.core.event.events.player.PlayerChatEvent;
import com.hypixel.hytale.server.core.universe.PlayerRef;

public class ExampleEvent {
    public static void onPlayerReady(PlayerReadyEvent event) {
        Player player = event.getPlayer();
        player.sendMessage(Message.raw("Welcome in the BEST server" + player.getDisplayName()));
        player.setFirstSpawn(true);
        player.getInventory().clear();
    }

    public static void onPlayerChat(PlayerChatEvent event) {
        PlayerRef player = event.getSender();
        String text = event.getContent();
        if (text.contains("ez")) {
            event.setCancelled(true);
            player.sendMessage(Message.raw("pas cool de dire ez"));
        }
    }
}