package dev.ilpen.tnttag.ArgValidator;

import dev.ilpen.tnttag.Utils;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class ArgValidator {
  /**
   * validates args, especially used in command args
   * @param sender the command sender
   * @param args args that to be validated (too many args ignored)
   * @param specs validation schema, specifiers
   * @return parsed objects, null if validation failed
   */
  public static Object[] validateAndParse(
      CommandSender sender,
      String[] args,
      ArgSpec... specs
  ) {
    // length check
    if (args.length < specs.length) {
      return null;
    }

    Object[] parsed = new Object[specs.length]; // allocate ENOUGH args
    // too many args ignored
    for (int i = 0; i < specs.length; i++) {
      try {
        var spec = specs[i];
        var a = args[i];
        if (spec.type() == ArgType.POSITION) {
          boolean isPlayerRelative = a.charAt(0) == '~';
          if (!isPlayerRelative) {
            parsed[i] = spec.type().parse(a);
            continue;
          }

          if (!(sender instanceof Player)) throw new Exception();
          Location pl = ((Player) sender).getLocation();
          double playerLoc = spec.name().equals("x") ? pl.getX() : (spec.name().equals("y") ? pl.getY() : pl.getZ());
          parsed[i] = Utils.parseLocation(a, playerLoc);
          continue;
        }
        parsed[i] = spec.type().parse(a);
      } catch (Exception e) {
        e.printStackTrace(System.err);
        return null;
      }
    }

    return parsed;
  }
}
