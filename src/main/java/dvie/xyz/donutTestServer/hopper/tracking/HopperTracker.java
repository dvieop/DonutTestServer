package dvie.xyz.donutTestServer.hopper.tracking;

import java.util.stream.Stream;

public interface HopperTracker {
    void add(BlockKey key);
    void remove(BlockKey key);
    Stream<BlockKey> stream();
}
