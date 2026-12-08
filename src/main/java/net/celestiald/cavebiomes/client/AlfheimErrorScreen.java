package net.celestiald.cavebiomes.client;

import net.celestiald.cavebiomes.compat.AlfheimConflict;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiErrorScreen;
import net.minecraftforge.fml.client.CustomModLoadingErrorDisplayException;

/**
 * The startup screen FML paints when {@link AlfheimConflict} refuses a pack.
 * FML keeps the screen up and stops the game; the player's only way past it is
 * removing Alfheim or returning the world height to vanilla.
 */
public class AlfheimErrorScreen extends CustomModLoadingErrorDisplayException {
    public AlfheimErrorScreen() {
        super(AlfheimConflict.TITLE, null);
    }

    /**
     * Throws the screen. Kept here so common code only references this client-only class
     * through a static call, which the JVM resolves lazily: a {@code throw new} in common
     * code makes the verifier load the class (and its client-only superclass) on a
     * dedicated server too.
     */
    public static void raise() {
        throw new AlfheimErrorScreen();
    }

    @Override
    public void initGui(GuiErrorScreen errorScreen, FontRenderer fontRenderer) {
        // The whole refusal is static text; nothing to set up.
    }

    @Override
    public void drawScreen(GuiErrorScreen errorScreen, FontRenderer fontRenderer,
            int mouseRelX, int mouseRelY, float tickTime) {
        int center = errorScreen.width / 2;
        drawCentered(fontRenderer, AlfheimConflict.TITLE, center, 30, 0xFF5555);
        int line = 60;
        for (String text : AlfheimConflict.messageLines()) {
            drawCentered(fontRenderer, text, center, line, 0xFFFFFF);
            line += 12;
        }
    }

    private static void drawCentered(FontRenderer fontRenderer, String text, int center,
            int y, int color) {
        fontRenderer.drawString(text, center - fontRenderer.getStringWidth(text) / 2, y, color);
    }
}
