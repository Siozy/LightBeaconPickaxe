package siozy.start.lightbeaconpickaxe.handlers;

import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;
import siozy.start.lightbeaconpickaxe.config.Config;

public class BlockPlaceHandler implements Listener {

    @EventHandler
    public void onPlace(BlockPlaceEvent e) {
        Player player = e.getPlayer();
        Block block = e.getBlockPlaced();

        if (block.getType() != Material.BEACON) return;

        if (player.hasPermission("lightbeaconpickaxe.admin")) return;

        e.setCancelled(true);
        Config.sendMessage(player, "cannotPlaceBeacon");
    }
}
