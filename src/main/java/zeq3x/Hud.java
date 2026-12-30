package zeq3x;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.ItemStack;

public class Hud {
    public static void render(DrawContext c) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.options.hudHidden) return;
        int w = c.getScaledWindowWidth(), h = c.getScaledWindowHeight();

        if (Module.KEYS.on) {
            key(c, "W", mc.options.forwardKey, 28, 6);
            key(c, "A", mc.options.leftKey, 6, 28);
            key(c, "S", mc.options.backKey, 28, 28);
            key(c, "D", mc.options.rightKey, 50, 28);
        }
        if (Module.ARMOR.on) {
            EquipmentSlot[] slots = {EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
            int y = h - 90;
            for (EquipmentSlot slot : slots) {
                ItemStack s = mc.player.getEquippedStack(slot);
                if (s.isEmpty()) continue;
                c.drawItem(s, 6, y);
                if (s.isDamageable()) text(c, String.valueOf(s.getMaxDamage() - s.getDamage()), 26, y + 4, 0xFFFFFFFF);
                y += 18;
            }
        }
        if (Module.POTIONS.on) {
            int y = 56;
            for (StatusEffectInstance e : mc.player.getStatusEffects()) {
                String time = e.isInfinite() ? "∞" : String.format("%d:%02d", e.getDuration() / 1200, e.getDuration() / 20 % 60);
                text(c, e.getEffectType().value().getName().getString() + " " + (e.getAmplifier() + 1) + "  " + time, 6, y, 0xFFD9B8FF);
                y += 11;
            }
        }
        if (Module.INVENTORY.on) {
            int x = w - 168, y = h - 62;
            c.fill(x - 3, y - 3, x + 165, y + 57, 0x99000000);
            for (int i = 0; i < 27; i++) {
                ItemStack s = mc.player.getInventory().getStack(i + 9);
                int sx = x + (i % 9) * 18, sy = y + (i / 9) * 18;
                c.drawItem(s, sx, sy);
                c.drawStackOverlay(mc.textRenderer, s, sx, sy);
            }
        }
        if (Module.TARGET.on && mc.targetedEntity instanceof LivingEntity t) {
            int x = w / 2 + 14, y = h / 2 + 10;
            c.fill(x, y, x + 110, y + 28, 0xCC17121F);
            text(c, t.getName().getString(), x + 5, y + 5, 0xFFFFFFFF);
            float part = Math.min(1f, t.getHealth() / t.getMaxHealth());
            c.fill(x + 5, y + 18, x + 5 + (int) (100 * part), y + 22, 0xFFB36BFF);
        }
        if (Module.LOW_HP.on && mc.player.getHealth() <= 6) {
            String s = "LOW HP";
            text(c, s, (w - mc.textRenderer.getWidth(s)) / 2, h / 2 - 30, 0xFFFF4444);
        }
    }

    private static void key(DrawContext c, String name, KeyBinding k, int x, int y) {
        c.fill(x, y, x + 20, y + 20, k.isPressed() ? 0xCCB36BFF : 0x99000000);
        text(c, name, x + 7, y + 6, 0xFFFFFFFF);
    }

    private static void text(DrawContext c, String s, int x, int y, int color) {
        c.drawTextWithShadow(MinecraftClient.getInstance().textRenderer, s, x, y, color);
    }
}
