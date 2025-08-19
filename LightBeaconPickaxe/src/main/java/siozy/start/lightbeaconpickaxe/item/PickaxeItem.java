package siozy.start.lightbeaconpickaxe.item;

import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.novasparkle.lunaspring.API.menus.items.NonMenuItem;
import org.novasparkle.lunaspring.API.util.service.managers.NBTManager;
import siozy.start.lightbeaconpickaxe.config.Config;

public class PickaxeItem extends NonMenuItem {
    public PickaxeItem(ConfigurationSection section, int amount) {
        super(section);
        this.setAmount(Math.max(amount, 1));
    }

    @Override
    public ItemStack getDefaultStack() {
        ItemStack itemStack = super.getDefaultStack();
        NBTManager.setString(itemStack, "lightPickaxeItem", "");
        return itemStack;
    }
    public static PickaxeItem createItem(int amount) {
        return new PickaxeItem(Config.getSection("item"), amount);
    }

    public static boolean isCustomItem(ItemStack itemStack) {
        return itemStack != null && !itemStack.getType().isAir() && NBTManager.hasTag(itemStack, "lightPickaxeItem");
    }


}
