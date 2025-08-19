package siozy.start.lightbeaconpickaxe.commands;

import org.bukkit.command.CommandSender;
import org.novasparkle.lunaspring.API.commands.Invocation;
import org.novasparkle.lunaspring.API.commands.annotations.Check;
import org.novasparkle.lunaspring.API.commands.annotations.SubCommand;
import siozy.start.lightbeaconpickaxe.config.Config;

@SubCommand(appliedCommand = "lightbeaconpickaxe", commandIdentifiers = "reload")
@Check(permissions = "lightbeaconpickaxe.admin", flags = {})
public class ReloadSubCommand implements Invocation {

    @Override
    public void invoke(CommandSender commandSender, String[] strings) {
        Config.reload();
        Config.sendMessage(commandSender, "reloaded");
    }
}