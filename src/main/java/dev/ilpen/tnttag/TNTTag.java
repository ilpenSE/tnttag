package dev.ilpen.tnttag;

import dev.ilpen.tnttag.Commands.BorderCmd;
import dev.ilpen.tnttag.Commands.HelpCmd;
import dev.ilpen.tnttag.Commands.StartCmd;

import dev.ilpen.tnttag.TabCompleters.BorderCompleter;
import dev.ilpen.tnttag.TabCompleters.EmptyCompleter;
import dev.ilpen.tnttag.TabCompleters.HelpCompleter;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.HashMap;

import static dev.ilpen.tnttag.TTLogger.*;

public final class TNTTag extends JavaPlugin {
  FileConfiguration configuration = getConfig();
  public static TNTTag instance;
  public static CommandManager commandManager;
	public static TNTManager tntManager;
  public static boolean isStarted = false;

  @Override
  public void onEnable() {
    instance = this;
    configuration.options().copyDefaults(true);
    saveConfig();
    ensureConfigs();

    commandManager = new CommandManager();
		tntManager = new TNTManager();

    TTCommand borderCmd = new TTCommand("border", "Sets or gets world border",
        "[center|size|shrink_velocity] [get|set]", new BorderCmd(), new BorderCompleter(), true);
    TTCommand helpCmd = new TTCommand("help", "Help about TNTTag's commands",
        "[<empty>|<command_name>]", new HelpCmd(), new HelpCompleter(), false);
		TTCommand startCmd = new TTCommand("start", "Start the TNT Tag game",
																			 "", new StartCmd(), new EmptyCompleter(), true);
		
    commandManager.registerCommand("border", borderCmd);
    commandManager.registerCommand("help", helpCmd);
		commandManager.registerCommand("start", startCmd);

    this.getCommand("tnttag").setExecutor(new CommandDispatcher());
    this.getCommand("tnttag").setTabCompleter(new TabCompleterDispatcher());
  }

  @Override
  public void onDisable() {
    log("Saving TNT Tag config...");
    saveConfig();
  }

  public static World getOverWorld() {
    return Bukkit.getWorlds().stream()
        .filter(w -> w.getEnvironment() == World.Environment.NORMAL)
        .findFirst()
        .orElse(null); // gets OVERWORLD
  }

  public Location getWorldCenter() {
    return Utils.stringToLocation(configuration.getString("border_center"));
  }

  public double getWorldBorderSize(boolean isConfig) {
    if (isConfig) return configuration.getDouble("border_size");
    return getOverWorld().getWorldBorder().getSize();
  }

  private void ensureConfigs() {
    HashMap<String, Object> defaultConfigs = new HashMap<>();
    defaultConfigs.put("border_center", "0, 0, 0");
    defaultConfigs.put("period", 600);
    defaultConfigs.put("final_period", 700);
    defaultConfigs.put("border_size", 300);
    defaultConfigs.put("border_shrink_velocity", 0.1);

    for (var e : defaultConfigs.entrySet()) {
      String k = e.getKey();
      Object v = e.getValue();
      if (configuration.getString(k) == null) {
        configuration.set(k, v);
      }
    }
  }

	public Object gets(String k) {
		return configuration.get(k);
	}

	public static boolean pEquals(Player p1, Player p2) {
		return p1.getUniqueId().equals(p2.getUniqueId());
	}
}
