package dvie.xyz.donutTestServer.hopper.transfer;

import org.bukkit.block.Hopper;

public final class HopperTransferService {

    private final TransferPolicy policy;

    public HopperTransferService(TransferPolicy policy) {
        this.policy = policy;
    }

    public int pushBatch(Hopper hopper, int batchSize) {
        return policy.transferOut(hopper, batchSize);
    }
}
