
package com.carvix.ai;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public final class CarvixScreen extends Screen {

    public CarvixScreen() {
        super(Text.literal("CARVIX AI"));
    }

    @Override
    protected void init() {
        int w = 220;
        int x = (width - w) / 2;
        int y = height / 2 - 35;

        addDrawableChild(ButtonWidget.builder(
                Text.literal(Autopilot.isEnabled()
                        ? "Остановить ИИ"
                        : "Включить ИИ"),
                button -> {
                    Autopilot.setEnabled(!Autopilot.isEnabled());
                    clearAndInit();
                })
                .dimensions(x, y, w, 20)
                .build());

        addDrawableChild(ButtonWidget.builder(
                Text.literal("Закрыть"),
                button -> close())
                .dimensions(x, y + 28, w, 20)
                .build());
    }

    @Override
    public void render(
            DrawContext context,
            int mouseX,
            int mouseY,
            float delta
    ) {
        // Не вызываем renderBackground вручную:
        // super.render уже обрабатывает фон.
        super.render(context, mouseX, mouseY, delta);

        context.drawCenteredTextWithShadow(
                textRenderer,
                "CARVIX AI",
                width / 2,
                height / 2 - 75,
                0xFFFFFFFF
        );

        context.drawCenteredTextWithShadow(
                textRenderer,
                Autopilot.status(),
                width / 2,
                height / 2 + 5,
                0xFFB9C5D6
        );

        context.drawCenteredTextWithShadow(
                textRenderer,
                "Right Shift — открыть меню",
                width / 2,
                height - 24,
                0xFF888888
        );
    }
}
