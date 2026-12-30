package zeq3x;

import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;
import net.minecraft.client.input.KeyInput;

public class MenuScreen extends Screen {
    private static boolean visualTab = false;

    public MenuScreen() { super(Text.literal("ZEQ3X")); }

    @Override
    public void render(DrawContext c, int mx, int my, float delta) {
        int x = width / 2 - 150, y = height / 2 - 80;
        c.fill(x, y, x + 300, y + 160, 0xEE17121F);
        c.fill(x, y, x + 300, y + 2, 0xFFB36BFF);
        label(c, "ZEQ3X", x + 10, y + 12, 0xFFB36BFF);
        label(c, "Visual", x + 70, y + 12, visualTab ? 0xFFFFFFFF : 0xFF77707F);
        label(c, "HUD", x + 120, y + 12, visualTab ? 0xFF77707F : 0xFFFFFFFF);
        int i = 0;
        for (Module m : Module.values()) {
            if (m.visual != visualTab) continue;
            int bx = x + 8 + (i % 2) * 146, by = y + 32 + (i / 2) * 28;
            c.fill(bx, by, bx + 138, by + 24, 0xFF282131);
            label(c, m.title, bx + 8, by + 8, 0xFFFFFFFF);
            c.fill(bx + 108, by + 7, bx + 130, by + 17, m.on ? 0xFFB36BFF : 0xFF55505C);
            int knob = m.on ? bx + 121 : bx + 109;
            c.fill(knob, by + 8, knob + 8, by + 16, 0xFFFFFFFF);
            i++;
        }
    }

    private void label(DrawContext c, String s, int x, int y, int color) {
        c.drawTextWithShadow(textRenderer, s, x, y, color);
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        double mx = click.x(), my = click.y();
        int x = width / 2 - 150, y = height / 2 - 80;
        if (my >= y + 6 && my < y + 26) {
            if (mx >= x + 65 && mx < x + 112) visualTab = true;
            if (mx >= x + 115 && mx < x + 150) visualTab = false;
        }
        int i = 0;
        for (Module m : Module.values()) {
            if (m.visual != visualTab) continue;
            int bx = x + 8 + (i % 2) * 146, by = y + 32 + (i / 2) * 28;
            if (mx >= bx && mx < bx + 138 && my >= by && my < by + 24) m.on = !m.on;
            i++;
        }
        return true;
    }

    @Override
    public boolean keyPressed(KeyInput input) {
        if (input.key() == GLFW.GLFW_KEY_RIGHT_SHIFT) { close(); return true; }
        return super.keyPressed(input);
    }

    @Override
    public boolean shouldPause() { return false; }
}
