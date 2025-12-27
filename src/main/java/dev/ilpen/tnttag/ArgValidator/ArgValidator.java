package dev.ilpen.tnttag.ArgValidator;

import org.bukkit.command.CommandSender;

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
        parsed[i] = specs[i].type().parse(args[i]);
      } catch (Exception e) {
        return null;
      }
    }

    return parsed;
  }
}
