package dvie.xyz.donutTestServer.hopper.config;

import dev.splityosis.sysengine.configlib.configuration.Configuration;
import dvie.xyz.donutTestServer.DonutTestServer;

public class HopperConfig implements Configuration {

    public static HopperConfig getInstance() {
        return DonutTestServer.instance.getHopperConfig();
    }

    @Field public int periodTicks = 6;
    @Field public int itemsPerTransfer = 12;
    @Field public boolean cancelVanilla = true;
}
