package com.example.watertick;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class WaterTickScreen extends Screen {
    public WaterTickScreen() {
        super(Text.literal("WaterTick"));
    }

    private static Text enabledText() {
        return Text.literal("Enabled: " + (Config.enabled ? "ON" : "OFF"));
    }

    private static Text delayText() {
        return Text.literal("Pick-up delay: " + Config.delay + (Config.delay == 1 ? " tick" : " ticks"));
    }

    @Override
    protected void init() {
        int cx = this.width / 2;
        int y = this.height / 2 - 35;

        addDrawableChild(ButtonWidget.builder(enabledText(), b -> {
            Config.enabled = !Config.enabled;
            b.setMessage(enabledText());
        }).dimensions(cx - 100, y, 200, 20).build());

        addDrawableChild(ButtonWidget.builder(delayText(), b -> {
            Config.delay = (Config.delay + 1) % (Config.MAX_DELAY + 1);
            b.setMessage(delayText());
        }).dimensions(cx - 100, y + 26, 200, 20).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Done"), b -> close())
                .dimensions(cx - 100, y + 60, 200, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, this.height / 2 - 60, 0xFFFFFFFF);
        context.drawCenteredTextWithShadow(this.textRenderer,
                Text.literal("0 = place and pick up in the same tick"), this.width / 2, this.height / 2 + 50, 0xFFAAAAAA);
    }

    @Override
    public void close() {
        Config.save();
        super.close();
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
