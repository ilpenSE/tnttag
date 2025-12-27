package dev.ilpen.tnttag;

import java.util.logging.Level;

import static org.bukkit.Bukkit.getLogger;

public class TTLogger {
  public static void log(String str, Object... params) {
    getLogger().log(Level.INFO, "[TNT Tag] " + str, params);
  }

  public static void lerr(String str, Object... params) {
    getLogger().log(Level.SEVERE, "[TNT Tag] ERROR: " + str, params);
  }

  public static void lwrn(String str, Object... params) {
    getLogger().log(Level.WARNING, "[TNT Tag] " + str, params);
  }
}
