package dvie.xyz.donutTestServer.hopper.tracking;

import java.util.UUID;

public record BlockKey(UUID worldId, int x, int y, int z) {}
