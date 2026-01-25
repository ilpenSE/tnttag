package dev.ilpen.tnttag;

import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.SoundCategory;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.GameMode;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Team;
import org.bukkit.ChatColor;

import java.util.ArrayList;
import java.util.concurrent.ThreadLocalRandom;

import static dev.ilpen.tnttag.MessageManager.*;
import static dev.ilpen.tnttag.TNTTag.*;

public class TNTManager {
	// constants
	final PotionEffectType glowingEffectType = PotionEffectType.GLOWING;
	final Sound tntSound = Sound.ENTITY_TNT_PRIMED;
	final EquipmentSlot headSlot = EquipmentSlot.HEAD;
	
	Player taggedPlayer = null;
	PotionEffect glowingEffect;
	ItemStack tnt = new ItemStack(Material.TNT);
	ArrayList<Player> deads = new ArrayList<>();
	ArrayList<Player> alives = new ArrayList<>(Bukkit.getOnlinePlayers());
	
	public TNTManager() {
		glowingEffect = new PotionEffect(glowingEffectType, PotionEffect.INFINITE_DURATION, 1);
	}

	public Player player() { return taggedPlayer; }

	public boolean isTagged(Player p) {
		return pEquals(taggedPlayer, p);
	}

	public ArrayList<Player> getAlives() { return alives; }
	public ArrayList<Player> getDeads() { return deads; }

	public boolean isAlive(Player p) { return alives.contains(p); }
	public boolean isDead (Player p) { return deads.contains(p); }

	// randomly tags some one
	public Player tagRandom() {
		Player r = alives.get(ThreadLocalRandom.current().nextInt(alives.size()));
		tag(r);
		sendMessage("{0} is the TNT, Run Away!", r.getName());
		return r;
	}

	// main tnt tagging function accepts player to tag
	public Player tag(Player p) {
		// check if he's dead
		if (isDead(p)) return null;
		
		// player cannot tag himself
		if (p == taggedPlayer) return taggedPlayer;
			
		// update internal memory
		Player old = taggedPlayer;
		taggedPlayer = p;

		// clear old player IF EXISTS
		// old player can be null if game is started
		if (old != null) {
			// remove his effect
			old.removePotionEffect(glowingEffectType);
			// remove his tnt
			old.getInventory().setItem(headSlot, null);
		}
		
		// make tagged player wear TNT in their head
		taggedPlayer.getInventory().setItem(headSlot, tnt);
		// add glowing effect to player
		taggedPlayer.addPotionEffect(glowingEffect);

    // play TNT primed sound (entity.tnt.primed) at tagged player location
		getOverWorld().playSound(taggedPlayer.getLocation(), tntSound, SoundCategory.MASTER,
																			1.0f, 1.0f);
		return old;
	}

	public void killTagged() {
		deads.add(taggedPlayer);
		taggedPlayer.setGameMode(GameMode.SPECTATOR);
		getOverWorld().playSound(taggedPlayer.getLocation(), Sound.ENTITY_GENERIC_EXPLODE,
														 SoundCategory.MASTER, 1.0f, 1.0f);
		spitInventory(taggedPlayer);
		taggedPlayer.sendTitle(ChatColor.RED + "YOU DIED!", "", 10, 20*5, 20);
		sendMessage("{0} is eliminated!", taggedPlayer.getName());
		taggedPlayer = null;
	}

	public void setRedGlow(Player player) {
    Scoreboard board = Bukkit.getScoreboardManager().getMainScoreboard();
    Team redTeam = board.getTeam("RedGlow");

    if (redTeam == null) {
			redTeam = board.registerNewTeam("RedGlow");
			redTeam.setColor(ChatColor.RED);
    }

    redTeam.addEntry(player.getName());
    player.setGlowing(true);
	}

	// spits out all of inventory of player
	// naturally drops everything like death
	void spitInventory(Player p) {
		World w = p.getWorld();
		Location loc = p.getLocation();
		PlayerInventory inv = p.getInventory();

    // main inventory
		for (ItemStack item : inv.getContents()) {
			if (item != null && item.getType() != Material.AIR) {
        w.dropItemNaturally(loc, item);
			}
		}

    // armor
		for (ItemStack item : inv.getArmorContents()) {
			if (item != null && item.getType() != Material.AIR) {
        w.dropItemNaturally(loc, item);
			}
		}

    // offhand
		ItemStack offhand = inv.getItemInOffHand();
		if (offhand.getType() != Material.AIR) {
			w.dropItemNaturally(loc, offhand);
		}

    // clear inventory after fake death
		inv.clear();
		inv.setArmorContents(null);
		inv.setItemInOffHand(null);
	}
}
