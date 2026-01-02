package dev.ilpen.tnttag.TabCompleters;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;

import java.util.Arrays;
import java.util.List;

public class BorderCompleter implements TabCompleter {
  @Override
  public List<String> onTabComplete(CommandSender commandSender, Command command, String s, String[] args) {
    if (args.length == 1) return List.of("center", "size", "shrink_velocity");
    if (args.length == 2) return List.of("get", "set");
    return List.of();
  }
}
