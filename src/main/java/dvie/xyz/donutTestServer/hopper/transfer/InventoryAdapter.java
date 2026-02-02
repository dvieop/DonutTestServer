package dvie.xyz.donutTestServer.hopper.transfer;

import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.util.Map;

public class InventoryAdapter {

    public int insertUpTo(Inventory dest, ItemStack stackType, int amount) {
        if (amount <= 0) return 0;

        ItemStack moving = stackType.clone();
        moving.setAmount(amount);

        Map<Integer, ItemStack> leftover = dest.addItem(moving);
        int notMoved = leftover.values().stream().mapToInt(ItemStack::getAmount).sum();
        return amount - notMoved;
    }
}
