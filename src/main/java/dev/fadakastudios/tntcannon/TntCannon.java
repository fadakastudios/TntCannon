package dev.fadakastudios.tntcannon;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.plugin.java.JavaPlugin;

public final class TntCannon extends JavaPlugin implements Listener {

    private static final int RANGE = 100;      // how far you can aim (blocks)
    private static final int DROP_HEIGHT = 30; // how high above the target TNT spawns
    private static final int RING_SIZE = 8;    // TNT in the outer ring
    private static final double RADIUS = 3.0;  // ring radius (blocks)

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
        getLogger().info("TntCannon enabled - right-click with a fishing rod to fire.");
    }

    @EventHandler
    public void onRightClick(PlayerInteractEvent event) {
        if (event.getHand() != EquipmentSlot.HAND) return;
        Action action = event.getAction();
        if (action != Action.RIGHT_CLICK_AIR && action != Action.RIGHT_CLICK_BLOCK) return;

        Player player = event.getPlayer();
        if (player.getInventory().getItemInMainHand().getType() != Material.FISHING_ROD) return;

        Block target = player.getTargetBlockExact(RANGE);
        if (target == null) {
            player.sendMessage(Component.text("No target in range.", NamedTextColor.RED));
            return;
        }

        event.setCancelled(true);
        fireStrike(target.getLocation().add(0.5, DROP_HEIGHT, 0.5));
        player.sendMessage(Component.text("Orbital strike incoming!", NamedTextColor.GOLD));
    }

    private void fireStrike(Location center) {
        World world = center.getWorld();
        spawnTnt(world, center);
        for (int i = 0; i < RING_SIZE; i++) {
            double angle = 2 * Math.PI * i / RING_SIZE;
            Location spot = center.clone().add(Math.cos(angle) * RADIUS, 0, Math.sin(angle) * RADIUS);
            spawnTnt(world, spot);
        }
    }

    private void spawnTnt(World world, Location location) {
        world.spawn(location, TNTPrimed.class, tnt -> tnt.setFuseTicks(80));
    }
}