package gg.modl.minecraft.paper;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;

public class Colors {
    private static final MiniMessage MM = MiniMessage.miniMessage();

    public static Component get(String string) {
        return MM.deserialize(string);
    }
}