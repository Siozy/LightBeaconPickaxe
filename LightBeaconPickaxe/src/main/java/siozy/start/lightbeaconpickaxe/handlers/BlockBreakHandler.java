package siozy.start.lightbeaconpickaxe.handlers;

import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.inventory.ItemStack;
import siozy.start.lightbeaconpickaxe.config.Config;
import siozy.start.lightbeaconpickaxe.item.PickaxeItem;

public class BlockBreakHandler implements Listener {

    @EventHandler
    public void onBreak(BlockBreakEvent e) {
        Player player = e.getPlayer();
        Block block = e.getBlock();
        ItemStack item = player.getInventory().getItemInMainHand();

        if (!(block.getType() == Material.BEACON)) return;

        if (player.hasPermission("lightbeaconpickaxe.admin")) return;

        if (!PickaxeItem.isCustomItem(item)) {
            Config.sendMessage(player, "onBreakBeaconWithout");
            return;
        }

        e.setCancelled(true);
        player.getInventory().setItemInMainHand(null);
        block.setType(Material.AIR);
        block.getWorld().dropItemNaturally(block.getLocation(), new ItemStack(Material.DIAMOND)); // Пример, тут должен падать предмет из апишки LightSpheres
        Config.sendMessage(player, "onBreakBeaconWith");


    }
}
