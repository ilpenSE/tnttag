package dev.ilpen.tnttag.TabCompleters;

import dev.ilpen.tnttag.TNTTag;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;

import java.util.List;

public class HelpCompleter implements TabCompleter {
  @Override
  public List<String> onTabComplete(CommandSender commandSender, Command command, String s, String[] strings) {
    if (strings.length == 1) return TNTTag.commandManager.getAllCommandStrings();
    return List.of();
  }
}
