package dev.ilpen.tnttag;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class CommandManager {
  private HashMap<String, TTCommand> COMMANDS;
  public CommandManager() {
    COMMANDS = new HashMap<>();
  }

  public ArrayList<String> getAllCommandStrings() {
    return new ArrayList<>(COMMANDS.keySet());
  }

  public TTCommand getCommand(String cmd) {
    if (!COMMANDS.containsKey(cmd)) return null;
    // label, aliases, description, usage, perms
    return COMMANDS.get(cmd);
  }

  public void registerCommand(String cmd, TTCommand command) {
    if (COMMANDS.containsKey(cmd)) return;
    COMMANDS.put(cmd, command);
  }

  public List<String> applyTabCompleter(CommandSender commandSender, Command commandClass, String s, String[] args) {
    if (!COMMANDS.containsKey(s)) return List.of();

    return COMMANDS.get(s).tabCompleter().onTabComplete(commandSender, commandClass, s, args);
  }

  public boolean execute(CommandSender commandSender, Command commandClass, String s, String[] args) {
    if (!COMMANDS.containsKey(s)) return false;
    return COMMANDS.get(s).commandExecutor().onCommand(commandSender, commandClass, s, args);
  }

}
