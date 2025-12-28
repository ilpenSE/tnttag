package dev.ilpen.tnttag;

import org.bukkit.command.CommandExecutor;
import org.bukkit.command.TabCompleter;

public record TTCommand(String label, String description, String usage, CommandExecutor commandExecutor,
                        TabCompleter tabCompleter, boolean requiredOp) {
  @Override
  public String usage() {
    // smth like /tt border center get
    return "/tt " + label + " " + usage;
  }
}