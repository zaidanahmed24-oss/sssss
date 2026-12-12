package com.example.wardenrod;

import org.bukkit.NamespacedKey;
import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

public final class WardenRodPlugin extends JavaPlugin {

    private NazdragonController dragons;

    @Override
    public void onEnable() {
        NamespacedKey typeKey = new NamespacedKey(this, "rod_type");
        NamespacedKey legacyWardenKey = new NamespacedKey(this, "warden_rod");
        NamespacedKey wardenKey = new NamespacedKey(this, "buffed_warden");
        NamespacedKey ownerKey = new NamespacedKey(this, "army_owner");
        NamespacedKey dragonKey = new NamespacedKey(this, "nazdragon");

        RodItem rodItem = new RodItem(typeKey, legacyWardenKey);
        ArmySpawner army = new ArmySpawner(ownerKey);
        FallProtection fallProtection = new FallProtection();
        WindLauncher wind = new WindLauncher(fallProtection);
        dragons = new NazdragonController(this, fallProtection, dragonKey);

        PluginCommand cmd = getCommand("rods");
        if (cmd != null) {
            WardenRodCommand executor = new WardenRodCommand(rodItem);
            cmd.setExecutor(executor);
            cmd.setTabCompleter(executor);
        }

        var pm = getServer().getPluginManager();
        pm.registerEvents(new RodGuiListener(rodItem), this);
        pm.registerEvents(new FishListener(this, rodItem, wardenKey, army, wind, dragons), this);
        pm.registerEvents(new ArmyProtectionListener(ownerKey), this);
        pm.registerEvents(fallProtection, this);
        pm.registerEvents(dragons, this);
        dragons.start();

        getLogger().info("Fishing rods enabled: smp kit, cart kit, wind, warden, army, nazdragon.");
    }

    @Override
    public void onDisable() {
        if (dragons != null) dragons.shutdown(); // don't leave riderless dragons behind
    }
}
