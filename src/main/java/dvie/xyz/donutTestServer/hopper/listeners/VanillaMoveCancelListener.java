package dvie.xyz.donutTestServer.hopper.listeners;

import dvie.xyz.donutTestServer.hopper.config.HopperConfig;
import org.bukkit.block.Hopper;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryMoveItemEvent;
import org.bukkit.inventory.InventoryHolder;

public final class VanillaMoveCancelListener implements Listener {

    private final HopperConfig config;

    public VanillaMoveCancelListener(HopperConfig config) {
        this.config = config;
    }

    @EventHandler
    public void onVanillaMove(InventoryMoveItemEvent e) {
        if (!config.cancelVanilla) return;

        InventoryHolder holder = e.getSource().getHolder(false);
        if (holder instanceof Hopper) {
            e.setCancelled(true);
        }
    }
}
