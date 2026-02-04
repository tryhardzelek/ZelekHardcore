package me.zelek;

import org.bukkit.BanList;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class ZelekHardcore extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        Bukkit.getPluginManager().registerEvents(this, this);
        getLogger().info("ZelekHardcore wlaczony!");
    }

    @Override
    public void onDisable() {
        getLogger().info("ZelekHardcore wylaczony!");
    }

    @EventHandler
    public void onPlayerDeath(PlayerDeathEvent event) {
        Player player = event.getEntity();

        Bukkit.getBanList(BanList.Type.NAME).addBan(
                player.getName(),
                "§cZginąłeś! oznacza to koniec gry.",
                null,
                "ZelekHardcore"
        );

        Bukkit.getScheduler().runTaskLater(this, () ->
                player.kickPlayer("§cZginąłeś!\n§7Nie odrodzisz się!"),
                1L
        );
    }
}
