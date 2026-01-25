package dev.ilpen.tnttag.Events;

import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

import static dev.ilpen.tnttag.TNTTag.*;
import static dev.ilpen.tnttag.TTLogger.*;

public class PlayerDamage implements Listener {
	@EventHandler
	public void onPlayerDamage(EntityDamageByEntityEvent e) {
		if (!isStarted) return;
		// get damager as entity and check if it is Player
		Entity dmgr = e.getDamager();
		if (!(dmgr instanceof Player damager)) return;

		// same thing in damaged entity
		Entity dmgd = e.getEntity();
		if (!(dmgd instanceof Player damaged)) return;

    // Player cannot tag himself (nothing gonna change)
		if (pEquals(damager, damaged)) return;

		// if damager player has tnt, give it to damaged
		if (tntManager.isTagged(damager)) {
			tntManager.tag(damaged);
			log("New TNT tagged player: uuid: {0}, name: {1}", damaged.getUniqueId(), damaged.getName());
		}
	}
}
