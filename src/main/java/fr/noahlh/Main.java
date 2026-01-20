package fr.noahlh;

import com.hypixel.hytale.server.core.event.events.player.PlayerChatEvent;
import com.hypixel.hytale.server.core.event.events.player.PlayerReadyEvent;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import fr.noahlh.commands.HelloCommand;
import fr.noahlh.listeners.BlockBreakSystem;
import fr.noahlh.listeners.ExampleEvent;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

public class Main extends JavaPlugin {

    public Main(@NonNullDecl JavaPluginInit init) {
        super(init);
    }

    @Override
    protected void setup() {
        super.setup();
        this.getCommandRegistry().registerCommand(new HelloCommand("hello", "exemple command", false));
        //handle connection and display message to player
        this.getEventRegistry().registerGlobal(PlayerReadyEvent.class, ExampleEvent::onPlayerReady);
        //handle player chatting
        this.getEventRegistry().registerGlobal(PlayerChatEvent.class, ExampleEvent::onPlayerChat);
        // handle break event from player and cancel
        getEntityStoreRegistry().registerSystem(new BlockBreakSystem());
    }
}
