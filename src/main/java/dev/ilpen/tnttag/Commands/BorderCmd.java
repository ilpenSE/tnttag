package dev.ilpen.tnttag.Commands;

import dev.ilpen.tnttag.ArgValidator.ArgSpec;
import dev.ilpen.tnttag.ArgValidator.ArgType;
import dev.ilpen.tnttag.ArgValidator.ArgValidator;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Objects;

import static dev.ilpen.tnttag.MessageManager.sendMessage;
import static dev.ilpen.tnttag.MessageManager.sendError;
import static dev.ilpen.tnttag.TNTTag.*;
import static dev.ilpen.tnttag.Utils.*;

/**
 * Border Command
 * USE THIS COMMAND IN THE GAME, DO NOT SET WORLD BORDER BY YOUR HANDS!
 * Has these parameters: size, center, shrink_velocity
 * Size Parameter
 * Sets or gets world border size
 * Set has diameter parameter which is double
 * Get returns border diameter
 * Usage:
 * /tt border size get -> Gets world border diameter
 * /tt border size set [Diameter: double] -> Sets world border diameter, MAX/MIN: ±6e6 (±60 millions)

 * Border Center Parameter:
 * Sets or gets world border and player teleporting center
 * World border is just normal world border nothing fancy.
 * Player tp center is where do players be teleported into when start or a player gets eliminated
 * Usage:
 * /tt border center get -> Gets world border and TNT tag player center
 * /tt border center set [X: double] [Y: double] [Z: double] -> Sets tnt tag center for X, Y and Z
 *
 * Border Shrink Velocity Parameter:
 * Sets or gets world border shrink velocity
 * Shrink velocity's unit is m/s aka blocks per seconds (since 1 block = 1 meter in mc)
 * Usage:
 * /tt border shrink_velocity get -> Gets velocity (b/s)
 * /tt border shrink_velocity set [Velocity: double] -> Sets velocity
 */
public class BorderCmd implements CommandExecutor {
  @Override
  public boolean onCommand(CommandSender commandSender, Command command, String s, String[] args) {
    if (args.length <= 1) return false; // opstr and optype (get/set) is REQUIRED

    if (isStarted) return sendError(commandSender, "Game is started, you cannot use this command");

    String opcode = args[0];
    boolean isGet = args[1].equalsIgnoreCase("get");

    // args = 0 0 0
    String[] newArgs = new String[]{};
    if (!isGet) newArgs = Arrays.copyOfRange(args, 2, args.length);

    return switch (opcode) {
      case "center" -> handleCenter(isGet, newArgs, commandSender);
      case "size" -> handleSize(isGet, newArgs, commandSender);
      case "shrink_velocity" -> handleShrinkVelocity(isGet, newArgs, commandSender);
      default -> sendError(commandSender, INVALID_COMMAND);
    };
  }

  boolean handleCenter(boolean isGet, String[] args, CommandSender commandSender) {
    if (isGet)
			return sendMessage(commandSender, "World center: {0}", locationToString(instance.getWorldCenter()));

    // args: 0 0 0 or ~ ~ ~
    Object[] coordinates = ArgValidator.validateAndParse(commandSender, args,
        new ArgSpec("x", ArgType.POSITION),
        new ArgSpec("y", ArgType.POSITION),
        new ArgSpec("z", ArgType.POSITION));

    // this means validation failed
    if (coordinates == null) return sendError(commandSender, INVALID_POS_ERR_MSG);

    // we can safely use this
    double x = (double) coordinates[0];
    double y = (double) coordinates[1];
    double z = (double) coordinates[2];

    // to not get minecraft's world limit
    boolean isValidPos = isInRangeEE(x, MC_MIN_WORLD, MC_MAX_WORLD)
        && isInRangeEE(y, MC_MIN_WORLD, MC_MAX_WORLD)
        && isInRangeEE(z, MC_MIN_WORLD, MC_MAX_WORLD);

    if (!isValidPos) return sendError(commandSender, INVALID_POS_ERR_MSG);

    // set things
    String locstr = locationToString(x, y, z);
    instance.getConfig().set("border_center", locstr);
    getOverWorld().getWorldBorder().setCenter(x, z);
    sendMessage(commandSender, "The world center has been successfully set to {0}!", locstr);
    return true;
  }

  boolean handleSize(boolean isGet, String[] args, CommandSender commandSender) {
    if (isGet)
			return sendMessage(commandSender, "World border size: {0}", instance.getWorldBorderSize(true));

    Object[] p = ArgValidator.validateAndParse(commandSender, args,
        new ArgSpec("size", ArgType.DOUBLE));
    if (p == null) return sendError(commandSender, INVALID_SIZE_ERR_MSG);

    double size = (double) p[0];
    if (!isInRangeEE(size, MC_MIN_WORLD, MC_MAX_WORLD))
			return sendError(commandSender, INVALID_SIZE_ERR_MSG);

    getOverWorld().getWorldBorder().setSize(size,1);
    instance.getConfig().set("border_size", size);
    sendMessage(commandSender, "The world border size has been successfully set to {0}!", size);
    return true;
  }

  boolean handleShrinkVelocity(boolean isGet, String[] args, CommandSender commandSender) {
    if (isGet) return sendMessage(commandSender, "World border shrink velocity is {0} blocks/seconds",
        instance.getWorldBorderSize(true));

    // DO NOT CAST OBJECT[] TO DOUBLE[]!! -> OTHERWISE, JVM THROWS CCE
    Object[] p = ArgValidator.validateAndParse(commandSender, args,
        new ArgSpec("shrink_velocity", ArgType.DOUBLE));
    if (p == null) return sendError(commandSender, INVALID_SHRINK_VEL_ERR_MSG);

    double velocity = (double) p[0];
    if (!isInRangeIE(velocity, 0, 100)) return sendError(commandSender, INVALID_SHRINK_VEL_ERR_MSG);

    instance.getConfig().set("border_shrink_velocity", velocity);
    sendMessage(commandSender, "The world border shrink velocity has been successfully set to {0} blocks/seconds!", velocity);
    return true;
  }

}
