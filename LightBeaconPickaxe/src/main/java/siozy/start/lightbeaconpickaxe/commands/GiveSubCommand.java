package siozy.start.lightbeaconpickaxe.commands;

import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.novasparkle.lunaspring.API.commands.LunaCompleter;
import org.novasparkle.lunaspring.API.util.utilities.LunaMath;
import org.novasparkle.lunaspring.API.util.utilities.Utils;
import siozy.start.lightbeaconpickaxe.config.Config;
import siozy.start.lightbeaconpickaxe.item.PickaxeItem;

import java.util.List;

public class GiveSubCommand implements LunaCompleter {
    // /lightbeaconpickaxe give [player] [amount]
    @Override
    public List<String> tabComplete(CommandSender commandSender, List<String> list) {
        if (list.size() == 1) return Utils.getPlayerNicks(list.get(0));
        if (list.size() == 2) return List.of("<кол-во>");

        return null;
    }

    @Override
    public void invoke(CommandSender commandSender, String[] strings) {
        if (strings.length < 3) {
            Config.sendMessage(commandSender, "noArgs");
            return;
        }

        Player player = Bukkit.getPlayer(strings[1]);
        int amount = LunaMath.toInt(strings[2]);

        if (player == null || !player.isOnline()) {
            Config.sendMessage(commandSender, "playerNotFound", "target-%-" + strings[1]);
            return;
        }
        PickaxeItem item = PickaxeItem.createItem(amount);

        item.giveDefault(player);
        Config.sendMessage(commandSender, "successGive", "target-%-" + player.getName(), "amount-%-" + amount, "display-%-" + item.getDisplayName());
        Config.sendMessage(player, "onGet", "amount-%-" + amount, "display-%-" + item.getDisplayName());
    }
}
