package dev.ilpen.tnttag.Commands;

import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitTask;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

import org.bukkit.boss.BarColor;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BossBar;

import org.bukkit.entity.Player;
import org.bukkit.ChatColor;

import java.util.ArrayList;
import java.util.concurrent.ThreadLocalRandom;

import static dev.ilpen.tnttag.TNTTag.*;
import static dev.ilpen.tnttag.MessageManager.*;
import static org.bukkit.Bukkit.*;

/**
 * Start Command
 * Usage: /tt start
*/
public class StartCmd implements CommandExecutor {
	@Override
	public boolean onCommand(CommandSender commandSender, Command command, String s, String[] args) {
		if (isStarted) return sendError(commandSender, "Game is already started!");
		players = new ArrayList<>(Bukkit.getOnlinePlayers());
		if (players.isEmpty()) {
			return sendError(commandSender, "There are no players in the server.");
		}
		reset((short) 0);
		
		Player random = players.get(ThreadLocalRandom.current().nextInt(players.size()));
		tntManager.tag(random);
		
		sendMessage(commandSender, "The game has been started!");
		isStarted = true;
		return true;
	}

	BukkitTask task;
	short period = 0;
	long period_t = 0L;
	Player winner = null;
	ArrayList<Player> players;
	BossBar bbar = Bukkit.createBossBar("TNT Tag", BarColor.YELLOW, BarStyle.SEGMENTED_10);

	// max period is count of players - 2
	// 3 2 1 lets say we have 3 players
	// 0 1 -> last period = 1
	void reset(short per) {
		boolean isLast = per == tntManager.getAlives().size() - 2;
		period = per;
		period_t = instance.getConfig().getInt(isLast ? "final_period" : "period");
		// teleport everyone to center (even the dead ones)
		for (Player p : players) {
			p.teleport(instance.getWorldCenter());
		}
		
		if (isLast) {
			// make that 2 players red glow
			for (Player p : tntManager.getAlives()) {
				tntManager.setRedGlow(p);
			}
		}
		
		startTimer();
		// main loop for updating bossbar
		if (task == null) {
			task = new BukkitRunnable() {
					int seconds = Math.toIntExact(period_t);
					@Override
					public void run() {
						if ((seconds -= 1) <= 0) {
							task.cancel();
						} else {
							double progress = seconds / (double)period_t;
							bbar.setProgress(progress);
							bbar.setTitle(formatSeconds(seconds));
						}
					}
				}.runTaskTimer(instance, 0L, 20L);
		}
		if (isLast)
			sendMessage("This is the SUDDEN DEATH!");
	}

	void finish() {
		winner.sendTitle(ChatColor.GOLD + "YOU WON!", "", 10, 20*10, 20);
		sendMessage("Game is OVER. Winner is {0}", winner.getName());

		// clear fields to hot-restarts
		isStarted = false;
		winner = null;
	}
	
	// 3 2 1
	// 0 1 2
	void startTimer() {
		getScheduler().scheduleSyncDelayedTask(instance, () -> {
				// kill tagged
				tntManager.killTagged();
				if (period == tntManager.getAlives().size() - 2) {
					winner = tntManager.getAlives().getFirst();
					finish();
					return;
				}
        // tag someone else except dead ones
				tntManager.tagRandom();

				period += 1;
				reset(period);
		}, 20L * period_t);
	}

	String formatSeconds(int secs) {
		String s = "";
		int seconds = secs    % 60;
		int minutes = secs    / 60;
		int hours =   minutes / 60;
		if (hours > 0) {
			s += hours + " Hours ";
		}
		if (minutes > 0) {
			s += minutes + " Minutes ";
		}
		s += seconds + " Seconds";
		return s;
	}
}
