package dev.ilpen.tnttag;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.text.MessageFormat;

import static dev.ilpen.tnttag.TTLogger.*;

public class MessageManager {
  // [TNT Tag] [ERROR] error message
  // [TNT Tag] [WARN] warning message
  // [TNT Tag] info or anything else
  public static String PLUGIN_PREFIX = getPrefix(ChatColor.AQUA + "TNT Tag");
  public static String WARN_PREFIX = getPrefix(ChatColor.YELLOW + "WARN");
  public static String ERROR_PREFIX = getPrefix(ChatColor.RED + "ERROR");

  private static String getPrefix(String msg) {
    return ChatColor.GOLD + "[" + msg + ChatColor.GOLD + "] " + ChatColor.RESET;
  }

  // 0 = info, 1 = warning, 2 = error
  static void sendMessageGeneric(int level, CommandSender sender,
																 String pattern, Object... params) {
		// broadcasts if sender is NULL
		if (sender == null) {
			String msg = MessageFormat.format(pattern, params);
			if (level == 0) Bukkit.broadcastMessage(PLUGIN_PREFIX + msg);
      else if (level == 1) Bukkit.broadcastMessage(PLUGIN_PREFIX + WARN_PREFIX + msg);
      else Bukkit.broadcastMessage(PLUGIN_PREFIX + ERROR_PREFIX + msg);
			return;
		}

		Player p = null;
    if (sender instanceof Player) p = (Player)sender;

    if (p == null) {
      if (level == 0) log(pattern, params);
      else if (level == 1) lwrn(pattern, params);
      else lerr(pattern, params);
    } else {
      // uses java.util.logging.Logger's {0}, {1} style formatting
      String msg = MessageFormat.format(pattern, params);
      if (level == 0) p.sendMessage(PLUGIN_PREFIX + msg);
      else if (level == 1) p.sendMessage(PLUGIN_PREFIX + WARN_PREFIX + msg);
      else p.sendMessage(PLUGIN_PREFIX + ERROR_PREFIX + msg);
    }
  }

	public static void sendMessage(String message, Object... params) {
		sendMessageGeneric(0, null, message, params);
  }

  public static boolean sendMessage(CommandSender sender, String message, Object... params) {
    sendMessageGeneric(0, sender, message, params);
    return true;
  }

  public static boolean sendError(CommandSender sender, String errorMessage, Object... params) {
    sendMessageGeneric(2, sender, errorMessage, params);
    return false;
  }

  public static boolean sendWarning(CommandSender sender, String warningMessage, Object... params) {
    sendMessageGeneric(1, sender, warningMessage, params);
    return true; // warnings isnt supposed to be fatals
  }
}
