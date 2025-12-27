package dev.ilpen.tnttag;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import static dev.ilpen.tnttag.MessageManager.sendError;
import static dev.ilpen.tnttag.Utils.INVALID_COMMAND;

public class CommandManager {
  private HashMap<String, CommandExecutor> EXECUTORS;
  private HashMap<String, TabCompleter> COMPLETERS;
  public CommandManager() {
    EXECUTORS = new HashMap<>();
    COMPLETERS = new HashMap<>();
  }

  public ArrayList<String> getAllCommandStrings() {
    return new ArrayList<>(EXECUTORS.keySet());
  }

  public void registerCommand(String cmd, CommandExecutor commandExecutor, TabCompleter tabCompleter) {
    if (EXECUTORS.containsKey(cmd)) return;
    
    EXECUTORS.put(cmd, commandExecutor);
    COMPLETERS.put(cmd, tabCompleter);
  }

  public List<String> applyTabCompleter(CommandSender commandSender, Command commandClass, String s, String[] args) {
    if (!COMPLETERS.containsKey(s)) return List.of();

    return COMPLETERS.get(s).onTabComplete(commandSender, commandClass, s, args);
  }

  public boolean execute(CommandSender commandSender, Command commandClass, String s, String[] args) {
    if (!EXECUTORS.containsKey(s)) return sendError(commandSender, INVALID_COMMAND);
    return EXECUTORS.get(s).onCommand(commandSender, commandClass, s, args);
  }
}
