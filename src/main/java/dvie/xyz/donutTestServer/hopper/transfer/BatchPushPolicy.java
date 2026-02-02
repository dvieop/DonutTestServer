package dvie.xyz.donutTestServer.hopper.transfer;

import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.block.BlockState;
import org.bukkit.block.Hopper;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;

public class BatchPushPolicy implements TransferPolicy {
    private final InventoryAdapter inventoryAdapter;

    public BatchPushPolicy(InventoryAdapter inventoryAdapter) {
        this.inventoryAdapter = inventoryAdapter;
    }

    @Override
    public int transferOut(Hopper hopper, int maxItems) {
        Block hopperBlock = hopper.getBlock();
        if (hopperBlock.getType() != Material.HOPPER) return 0;

        BlockFace face;
        try {
            org.bukkit.block.data.type.Hopper data =
                    (org.bukkit.block.data.type.Hopper) hopperBlock.getBlockData();
            face = data.getFacing();
        } catch (ClassCastException e) {
            return 0;
        }

        Block destBlock = hopperBlock.getRelative(face);
        BlockState destState = destBlock.getState();
        if (!(destState instanceof InventoryHolder destHolder)) return 0;

        Inventory hopperInv = hopper.getInventory();
        Inventory destInv = destHolder.getInventory();

        int moved = 0;

        for (int slot = 0; slot < hopperInv.getSize() && moved < maxItems; slot++) {
            ItemStack stack = hopperInv.getItem(slot);
            if (stack == null || stack.getType().isAir()) continue;

            int want = Math.min(stack.getAmount(), maxItems - moved);
            int inserted = inventoryAdapter.insertUpTo(destInv, stack, want);
            if (inserted <= 0) continue;

            int remaining = stack.getAmount() - inserted;
            if (remaining <= 0) hopperInv.setItem(slot, null);
            else {
                stack.setAmount(remaining);
                hopperInv.setItem(slot, stack);
            }

            moved += inserted;
        }

        return moved;
    }
}
