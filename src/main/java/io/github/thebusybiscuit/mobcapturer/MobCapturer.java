package io.github.thebusybiscuit.mobcapturer;

import javax.annotation.Nonnull;

import org.bukkit.plugin.java.JavaPlugin;

import io.github.thebusybiscuit.mobcapturer.diagnostics.LegacyDoctorBridge;
import io.github.thebusybiscuit.mobcapturer.listeners.MobCaptureListener;
import io.github.thebusybiscuit.mobcapturer.listeners.PelletListener;
import io.github.thebusybiscuit.mobcapturer.setup.ModernMobSetup;
import io.github.thebusybiscuit.mobcapturer.setup.Registry;
import io.github.thebusybiscuit.mobcapturer.setup.Setup;
import io.github.thebusybiscuit.slimefun4.api.SlimefunAddon;
import io.github.thebusybiscuit.slimefun4.libraries.dough.config.Config;

/**
 * MobCapturer Slimefun addon.
 *
 * @author TheBusyBiscuit
 * @author ybw0014
 */
public class MobCapturer extends JavaPlugin implements SlimefunAddon {

    private static MobCapturer instance;

    private Registry registry;

    @Nonnull
    public static MobCapturer getInstance() {
        return instance;
    }

    private static void setInstance(@Nonnull MobCapturer plugin) {
        instance = plugin;
    }

    @Nonnull
    public static Registry getRegistry() {
        return getInstance().registry;
    }

    @Override
    public void onEnable() {
        setInstance(this);
        getLogger().info("✦ 🐾 Loading MobCapturer... ✦ | Original MobCapturer by TheBusyBiscuit and ybw0014 | Maintained by wickidcow");
        getLogger().info("Report issues: " + getBugTrackerURL());

        Config cfg = new Config(this);

        registry = new Registry(cfg);
        Setup.setup();
        ModernMobSetup.setup();
        LegacyDoctorBridge.register(this);

        new PelletListener(this);
        new MobCaptureListener(this);
    }

    @Override
    public void onDisable() {
        LegacyDoctorBridge.unregister(this);
    }

    @Override
    @Nonnull
    public String getBugTrackerURL() {
        return "https://github.com/wickidcow/SF_MobCapturer/issues";
    }

    @Override
    @Nonnull
    public JavaPlugin getJavaPlugin() {
        return this;
    }
}
