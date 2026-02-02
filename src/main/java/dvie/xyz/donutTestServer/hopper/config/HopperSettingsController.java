package dvie.xyz.donutTestServer.hopper.config;

import dvie.xyz.donutTestServer.hopper.engine.HopperEngine;

public final class HopperSettingsController {

    private HopperConfig current;
    private final HopperEngine engine;
    private final Runnable persistAction;

    public HopperSettingsController(HopperConfig initial, HopperEngine engine, Runnable persistAction) {
        this.current = initial;
        this.engine = engine;
        this.persistAction = persistAction;
    }

    public HopperConfig get() {
        return current;
    }

    public void apply(HopperConfig next) {
        this.current = next;

        engine.stop();
        engine.start();

        if (persistAction != null) persistAction.run();
    }
}
