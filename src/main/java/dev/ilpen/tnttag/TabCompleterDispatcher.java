package dev.ilpen.tnttag;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;

import java.util.Arrays;
import java.util.List;

public class TabCompleterDispatcher implements TabCompleter {
  @Override
  public List<String> onTabComplete(CommandSender commandSender, Command command, String s, String[] args) {
    if (args.length == 1) return TNTTag.commandManager.getAllCommandStrings();

    String cmd = args[0];
    String[] newArgs = Arrays.copyOfRange(args, 1, args.length);
    return TNTTag.commandManager.applyTabCompleter(commandSender, command, cmd, newArgs);
  }
}
