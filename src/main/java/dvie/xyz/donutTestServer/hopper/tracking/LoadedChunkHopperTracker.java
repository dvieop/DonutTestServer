package dvie.xyz.donutTestServer.hopper.tracking;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Stream;

public class LoadedChunkHopperTracker implements HopperTracker {
    private final Set<BlockKey> set = ConcurrentHashMap.newKeySet();

    @Override public void add(BlockKey key) { set.add(key); }
    @Override public void remove(BlockKey key) { set.remove(key); }
    @Override public Stream<BlockKey> stream() { return set.stream(); }
}
