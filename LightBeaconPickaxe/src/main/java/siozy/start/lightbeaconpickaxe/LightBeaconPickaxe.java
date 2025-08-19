package siozy.start.lightbeaconpickaxe;

import org.bukkit.plugin.java.JavaPlugin;
import org.novasparkle.lunaspring.LunaPlugin;

public final class LightBeaconPickaxe extends LunaPlugin {
    private static LightBeaconPickaxe instance;

    @Override
    public void onEnable() {
        instance = this;

        super.onEnable();
        // Plugin startup logic

    }

    @Override
    public void onDisable() {
        super.onDisable();
        // Plugin shutdown logic
    }

    public static LightBeaconPickaxe getInstance() {
        return instance;
    }
}
