package dvie.xyz.donutTestServer.hopper.engine;

import dvie.xyz.donutTestServer.hopper.config.HopperConfig;
import dvie.xyz.donutTestServer.hopper.tracking.BlockKey;
import dvie.xyz.donutTestServer.hopper.tracking.HopperTracker;
import dvie.xyz.donutTestServer.hopper.transfer.HopperTransferService;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.BlockState;
import org.bukkit.block.Hopper;

public final class BatchHopperEngine implements HopperEngine {

    private final HopperConfig config;
    private final HopperTracker tracker;
    private final HopperTransferService transfers;
    private final TickScheduler scheduler;

    public BatchHopperEngine(
            HopperConfig config,
            HopperTracker tracker,
            HopperTransferService transfers,
            TickScheduler scheduler
    ) {
        this.config = config;
        this.tracker = tracker;
        this.transfers = transfers;
        this.scheduler = scheduler;
    }

    @Override
    public void start() {
        scheduler.scheduleRepeating(this::tick, 1L, config.periodTicks);
    }

    @Override
    public void stop() {
        scheduler.cancel();
    }

    private void tick() {
        tracker.stream().forEach(this::processHopper);
    }

    private void processHopper(BlockKey key) {
        World world = Bukkit.getWorld(key.worldId());
        if (world == null) return;

        var block = world.getBlockAt(key.x(), key.y(), key.z());
        if (block.getType() != Material.HOPPER) return;

        BlockState state = block.getState();
        if (!(state instanceof Hopper hopper)) return;

        transfers.pushBatch(hopper, config.itemsPerTransfer);
    }
}
