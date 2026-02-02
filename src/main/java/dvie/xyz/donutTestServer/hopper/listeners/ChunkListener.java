package dvie.xyz.donutTestServer.hopper.listeners;

import dvie.xyz.donutTestServer.hopper.tracking.BlockKey;
import dvie.xyz.donutTestServer.hopper.tracking.HopperTracker;
import org.bukkit.Material;
import org.bukkit.block.BlockState;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.world.ChunkLoadEvent;
import org.bukkit.event.world.ChunkUnloadEvent;

public final class ChunkListener implements Listener {

    private final HopperTracker tracker;

    public ChunkListener(HopperTracker tracker) {
        this.tracker = tracker;
    }

    @EventHandler
    public void onChunkLoad(ChunkLoadEvent e) {
        for (BlockState te : e.getChunk().getTileEntities()) {
            if (te.getType() == Material.HOPPER) {
                var b = te.getBlock();
                tracker.add(new BlockKey(b.getWorld().getUID(), b.getX(), b.getY(), b.getZ()));
            }
        }
    }

    @EventHandler
    public void onChunkUnload(ChunkUnloadEvent e) {
        for (BlockState te : e.getChunk().getTileEntities()) {
            if (te.getType() == Material.HOPPER) {
                var b = te.getBlock();
                tracker.remove(new BlockKey(b.getWorld().getUID(), b.getX(), b.getY(), b.getZ()));
            }
        }
    }
}
