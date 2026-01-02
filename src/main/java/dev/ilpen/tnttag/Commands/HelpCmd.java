package dev.ilpen.tnttag.Commands;

import dev.ilpen.tnttag.TNTTag;
import dev.ilpen.tnttag.TTCommand;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

import java.util.ArrayList;

import static dev.ilpen.tnttag.MessageManager.sendMessage;
import static dev.ilpen.tnttag.Utils.DASHES;
import static dev.ilpen.tnttag.Utils.capitalizeString;

public class HelpCmd implements CommandExecutor {
  @Override
  public boolean onCommand(CommandSender commandSender, Command command, String s, String[] args) {
    if (args.length >= 1) {
      printCommand(commandSender, args[0], false);
      return true;
    }

    sendMessage(commandSender, "{0} TNT Tag Commands {0}", DASHES);
    sendMessage(commandSender, "/tt or /tnttag: " + ChatColor.AQUA + "The main dispatcher command");
    sendMessage(commandSender, ChatColor.AQUA + "Every command is sub-command of this command.");
    sendMessage(commandSender, ChatColor.AQUA + "Use this command to execute this plugins commands");

    ArrayList<String> cmds = TNTTag.commandManager.getAllCommandStrings();
    for (int i = 0; i < cmds.size(); i++) {
      printCommand(commandSender, cmds.get(i), i == cmds.size() - 1);
    }
    return true;
  }

  void printCommand(CommandSender commandSender, String cmd, boolean shouldPrintLastLine) {
    TTCommand cmdClass = TNTTag.commandManager.getCommand(cmd);
    sendMessage(commandSender, "{0} {1} Command {0}", DASHES, capitalizeString(cmd));
    sendMessage(commandSender, "Description: {0}", cmdClass.description());
    sendMessage(commandSender, "Usage: {0}", cmdClass.usage());
    sendMessage(commandSender, "Requires OP permission: {0}", cmdClass.requiredOp());
    if (shouldPrintLastLine) sendMessage(commandSender, " ");
  }
}
