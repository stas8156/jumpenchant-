package com.example.jumpenchant.client;

import com.example.jumpenchant.JumpState;
import java.util.List;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import net.minecraft.util.Language;

public class JumpEnchantClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        HudRenderCallback.EVENT.register(JumpEnchantClient::render);
    }

    private static void render(DrawContext ctx, RenderTickCounter tick) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.options.hudHidden) return;
        TextRenderer tr = mc.textRenderer;

        int x = 6, y = 6, w = 170;
        int jumps = JumpState.jumps();
        int mult = JumpState.multiplier();

        ctx.fill(x, y, x + w, y + 56, 0xC01A1A2E);
        ctx.drawText(tr, "ПРЫЖКИ", x + 6, y + 5, 0xFFB0B0C8, false);
        String multLabel = "МНОЖИТЕЛЬ";
        ctx.drawText(tr, multLabel, x + w - 6 - tr.getWidth(multLabel), y + 5, 0xFFB0B0C8, false);

        MatrixStack m = ctx.getMatrices();
        m.push();
        m.scale(2f, 2f, 1f);
        ctx.drawText(tr, String.valueOf(jumps), (x + 6) / 2, (y + 16) / 2, 0xFFFFFFFF, true);
        String multText = "×" + mult + ".0";
        ctx.drawText(tr, multText, (x + w - 6) / 2 - tr.getWidth(multText), (y + 16) / 2, 0xFFFFFFFF, true);
        m.pop();

        int progress = jumps % 5;
        int bx = x + 6, by = y + 36, bw = w - 12;
        ctx.fill(bx, by, bx + bw, by + 4, 0xFF33334D);
        ctx.fill(bx, by, bx + bw * progress / 5, by + 4, 0xFFE8E060);
        String prog = progress + " / 5";
        ctx.drawText(tr, prog, x + (w - tr.getWidth(prog)) / 2, y + 43, 0xFFB0B0C8, false);

        List<JumpState.Entry> rows = JumpState.recent();
        for (int i = 0; i < rows.size(); i++) {
            int ry = y + 62 + i * 20;
            ctx.fill(x, ry, x + w, ry + 17, i == 0 ? 0xC02A5A3A : 0xC03A3A52);
            Text line = Text.empty().append(rows.get(i).item()).append(": ").append(rows.get(i).enchant());
            ctx.drawText(tr, Language.getInstance().reorder(tr.trimToWidth(line, w - 12)),
                    x + 6, ry + 5, 0xFFFFFFFF, false);
        }
    }
}
