package gg.modl.minecraft.spigot;

import gg.modl.minecraft.core.util.PluginLogger;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Optional;

public final class LoginValidationListeners {
    private LoginValidationListeners() {
    }

    public static Listener register(JavaPlugin plugin, LoginAdmission admission, PluginLogger logger) {
        Optional<PaperLoginValidation> paper = PaperLoginValidation.detect(admission, logger);
        if (paper.isPresent()) {
            paper.get().registerWith(plugin);
            return paper.get();
        }

        LegacyLoginValidation legacy;
        if (!SpigotPlugin.IS_PAPER) {
            legacy = new LegacyLoginValidation(admission);
        } else {
            try {
                legacy = (LegacyLoginValidation) Class.forName("gg.modl.minecraft.paper.LegacyLoginValidation").getConstructor(LoginAdmission.class).newInstance(admission);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        plugin.getServer().getPluginManager().registerEvents(legacy, plugin);
        return legacy;
    }
}
