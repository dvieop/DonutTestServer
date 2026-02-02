package dvie.xyz.donutTestServer;

import dev.splityosis.sysengine.commandlib.CommandLib;
import dev.splityosis.sysengine.commandlib.manager.CommandManager;
import dev.splityosis.sysengine.configlib.ConfigLib;
import dev.splityosis.sysengine.configlib.manager.ConfigManager;
import dev.splityosis.sysengine.configlib.manager.ConfigOptions;
import dvie.xyz.donutTestServer.hopper.config.HopperConfig;
import dvie.xyz.donutTestServer.hopper.engine.BatchHopperEngine;
import dvie.xyz.donutTestServer.hopper.engine.HopperEngine;
import dvie.xyz.donutTestServer.hopper.engine.TickScheduler;
import dvie.xyz.donutTestServer.hopper.listeners.BlockListener;
import dvie.xyz.donutTestServer.hopper.listeners.ChunkListener;
import dvie.xyz.donutTestServer.hopper.listeners.VanillaMoveCancelListener;
import dvie.xyz.donutTestServer.hopper.tracking.BlockKey;
import dvie.xyz.donutTestServer.hopper.tracking.HopperTracker;
import dvie.xyz.donutTestServer.hopper.tracking.LoadedChunkHopperTracker;
import dvie.xyz.donutTestServer.hopper.transfer.BatchPushPolicy;
import dvie.xyz.donutTestServer.hopper.transfer.HopperTransferService;
import dvie.xyz.donutTestServer.hopper.transfer.InventoryAdapter;
import dvie.xyz.donutTestServer.hopper.transfer.TransferPolicy;
import lombok.Getter;
import lombok.SneakyThrows;
import org.bukkit.Bukkit;
import org.bukkit.Chunk;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.BlockState;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;

public final class DonutTestServer extends JavaPlugin {

    @Getter
    private final ConfigManager configManager = ConfigLib.createConfigManager(this)
            .setConfigOptions(new ConfigOptions());

    @Getter private final CommandManager commandManager = CommandLib.createCommandManager(this);

    @Getter private HopperConfig hopperConfig;
    @Getter private HopperEngine engine;

    public static DonutTestServer instance;

    @Override
    public void onEnable() {
        instance = this;
        initializeConfig();
        initializeCommands();
        HopperTracker tracker = new LoadedChunkHopperTracker();

        for (World w : Bukkit.getWorlds()) {
            for (Chunk c : w.getLoadedChunks()) {
                for (BlockState te : c.getTileEntities()) {
                    if (te.getType() == Material.HOPPER) {
                        var b = te.getBlock();
                        tracker.add(new BlockKey(b.getWorld().getUID(), b.getX(), b.getY(), b.getZ()));
                    }
                }
            }
        }
        InventoryAdapter adapter = new InventoryAdapter();
        TransferPolicy policy = new BatchPushPolicy(adapter);
        HopperTransferService transfers = new HopperTransferService(policy);

        TickScheduler scheduler = new TickScheduler(this);
        engine = new BatchHopperEngine(hopperConfig, tracker, transfers, scheduler);

        var pm = getServer().getPluginManager();
        pm.registerEvents(new ChunkListener(tracker), this);
        pm.registerEvents(new BlockListener(tracker), this);
        pm.registerEvents(new VanillaMoveCancelListener(hopperConfig), this);

        engine.start();
    }

    @Override
    public void onDisable() {

    }

    @SneakyThrows
    public void initializeConfig() {
        hopperConfig = new HopperConfig();
        configManager.registerConfig(hopperConfig, new File(getDataFolder(), "hoppers.yml"));
    }

    @SneakyThrows
    public void initializeCommands() {

    }
}
