package net.vidkol;

import com.hypixel.hytale.server.core.event.events.player.PlayerReadyEvent;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import net.vidkol.commands.ExampleCommand;
import net.vidkol.components.PlayerRPGComponent;
import net.vidkol.events.ExampleEvent;
import net.vidkol.events.GiveXPEvent;
import net.vidkol.events.LevelUpEvent;
import net.vidkol.handlers.GiveXPHandler;
import net.vidkol.handlers.LevelUpHandler;
import net.vidkol.systems.PlayerJoinSystem;
import net.vidkol.systems.XPGainSystem;

import javax.annotation.Nonnull;

public class RpgSystemsTutorial extends JavaPlugin {

    public RpgSystemsTutorial(@Nonnull JavaPluginInit init) {
        super(init);
    }

    @Override
    protected void setup() {
        var registry = this.getEntityStoreRegistry();

        var rpgType = registry.registerComponent(
                PlayerRPGComponent.class,
                "MiniRPG_PlayerData",
                PlayerRPGComponent.CODEC
        );

        PlayerRPGComponent.setComponentType(rpgType);


        registry.registerSystem(new XPGainSystem());
        registry.registerSystem(new PlayerJoinSystem());

        this.getEventRegistry().register(GiveXPEvent.class, new GiveXPHandler());
        this.getEventRegistry().register(LevelUpEvent.class, new LevelUpHandler());

//        this.getCommandRegistry().registerCommand(new RPGCommand());


        this.getCommandRegistry().registerCommand(new ExampleCommand("example", "An example command"));
        this.getEventRegistry().registerGlobal(PlayerReadyEvent.class, ExampleEvent::onPlayerReady);
    }
}