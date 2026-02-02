package dvie.xyz.donutTestServer.hopper.transfer;

import org.bukkit.block.Hopper;

public interface TransferPolicy {
    int transferOut(Hopper hopper, int maxItems);
}
