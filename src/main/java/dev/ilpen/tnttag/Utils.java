package dev.ilpen.tnttag;

import org.bukkit.Location;

import java.util.Locale;

public class Utils {
  public static final String INVALID_COMMAND = "Please enter a valid command!";
  public static final String INVALID_POS_ERR_MSG = "Please enter a valid world position!";
  public static final String INVALID_SIZE_ERR_MSG = "Please enter a valid size!";
  public static final String INVALID_SHRINK_VEL_ERR_MSG = "Please enter a valid shrink velocity! Max: 100";
  public static final String DASHES = "-".repeat(8);
  public static double MC_MAX_WORLD = 3e6;
  public static double MC_MIN_WORLD = -3e6;

  // min, max are inclusive
  public static boolean isInRangeII(double d, double min, double max) {
    return (d >= min) && (d <= max);
  }

  // min inclusive, max exclusive
  public static boolean isInRangeIE(double d, double min, double max) {
    return (d >= min) && (d < max);
  }

  // min exclusive, max inclusive
  public static boolean isInRangeEI(double d, double min, double max) {
    return (d > min) && (d <= max);
  }

  // min, max are exclusive
  public static boolean isInRangeEE(double d, double min, double max) {
    return (d > min) && (d < max);
  }

  public static String locationToString(Location loc) {
    // Location{world="world",x=1,y=2,z=2.2} to "1, 2, 2.2"
    return loc.getX() + ", " + loc.getY() + ", " + loc.getZ();
  }

  public static String locationToString(double x, double y, double z) {
    return x + ", " + y + ", " + z;
  }

  public static Location stringToLocation(String str) {
    if (str == null) return new Location(TNTTag.getOverWorld(), 0, 0, 0);
    // str smth like: "1, 2, 3"
    double x, y, z;
    String[] splitted = str.trim().split(",");
    x = Double.parseDouble(splitted[0].trim());
    y = Double.parseDouble(splitted[1].trim());
    z = Double.parseDouble(splitted[2].trim());
    return new Location(TNTTag.getOverWorld(), x, y, z);
  }

  public static String capitalizeString(String str, Locale locale) {
    return str.substring(0, 1).toUpperCase(locale) + str.substring(1).toUpperCase(locale);
  }

  public static String capitalizeString(String str) {
    return capitalizeString(str, Locale.ROOT);
  }
}
