package gg.modl.minecraft.bungee;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ColorsTest {
    @Test
    void ampersandPairsThatAreNotColourCodesStayLiteral() {
        assertEquals("Tom & Jerry &z &x&#ff0000", Colors.get("Tom & Jerry &z &x&#ff0000").toPlainText());
    }
}
