package dvie.xyz.donutTestServer.hopper.engine;

import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitTask;

public final class TickScheduler {
    private final Plugin plugin;
    private BukkitTask task;

    public TickScheduler(Plugin plugin) {
        this.plugin = plugin;
    }

    public void scheduleRepeating(Runnable runnable, long delay, long period) {
        cancel();
        task = plugin.getServer().getScheduler().runTaskTimer(plugin, runnable, delay, period);
    }

    public void cancel() {
        if (task != null) task.cancel();
        task = null;
    }
}
