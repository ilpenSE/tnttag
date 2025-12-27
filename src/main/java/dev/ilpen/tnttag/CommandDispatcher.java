package dev.ilpen.tnttag;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

import java.util.Arrays;

import static dev.ilpen.tnttag.MessageManager.sendError;
import static dev.ilpen.tnttag.Utils.INVALID_COMMAND;

/**
 * Main command dispatcher
 * dispatches tnttag command to its executor and normalize args
 * example:
 * /tnttag center get -> return CenterCmd.onCommand(sender, command, "center", ["get"]);
 */
public class CommandDispatcher implements CommandExecutor {

  @Override
  public boolean onCommand(CommandSender commandSender, Command command, String s, String[] strings) {
    if (strings.length == 0) return sendError(commandSender, INVALID_COMMAND);

    String cmd = strings[0];
    String[] newArgs = Arrays.copyOfRange(strings, 1, strings.length);

    return TNTTag.commandManager.execute(commandSender, command, cmd, newArgs);
  }
}
