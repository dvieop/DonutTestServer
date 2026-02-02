package dvie.xyz.donutTestServer.hopper.listeners;

import dvie.xyz.donutTestServer.hopper.tracking.BlockKey;
import dvie.xyz.donutTestServer.hopper.tracking.HopperTracker;
import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;

public final class BlockListener implements Listener {

    private final HopperTracker tracker;

    public BlockListener(HopperTracker tracker) {
        this.tracker = tracker;
    }

    @EventHandler
    public void onPlace(BlockPlaceEvent e) {
        if (e.getBlockPlaced().getType() != Material.HOPPER) return;
        var b = e.getBlockPlaced();
        tracker.add(new BlockKey(b.getWorld().getUID(), b.getX(), b.getY(), b.getZ()));
    }

    @EventHandler
    public void onBreak(BlockBreakEvent e) {
        if (e.getBlock().getType() != Material.HOPPER) return;
        var b = e.getBlock();
        tracker.remove(new BlockKey(b.getWorld().getUID(), b.getX(), b.getY(), b.getZ()));
    }
}
