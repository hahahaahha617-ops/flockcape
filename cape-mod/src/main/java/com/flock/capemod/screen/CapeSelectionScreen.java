package com.flock.capemod.screen;

import com.flock.capemod.CapeData;
import com.flock.capemod.CapeManager;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.List;

public class CapeSelectionScreen extends Screen {
    private static final int CAPE_CARD_WIDTH = 80;
    private static final int CAPE_CARD_HEIGHT = 110;
    private static final int COLUMNS = 5;
    private static final int PADDING = 10;
    private static final int HEADER_HEIGHT = 40;

    private final List<CapeData> capes;
    private int scrollOffset = 0;

    public CapeSelectionScreen() {
        super(Text.literal("Flock Capes"));
        this.capes = new ArrayList<>(CapeManager.getAllCapes());
    }

    @Override
    protected void init() {
        super.init();
        int buttonWidth = 120;
        int buttonX = (this.width - buttonWidth) / 2;
        int buttonY = this.height - 30;

        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("Unequip Cape"),
                button -> CapeManager.unequipCape()
        ).dimensions(buttonX, buttonY, buttonWidth, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);

        context.drawCenteredTextWithShadow(this.textRenderer,
                Text.literal("Flock Capes - Select Your Cape"),
                this.width / 2, 10, 0xFFFFFF);

        String equippedText = CapeManager.hasCustomCape()
                ? "Equipped: " + CapeManager.getCape(CapeManager.getEquippedCapeId()).getDisplayName()
                : "No cape equipped";
        context.drawCenteredTextWithShadow(this.textRenderer,
                Text.literal(equippedText),
                this.width / 2, 24, 0xAAAAAA);

        int gridStartX = (this.width - (COLUMNS * (CAPE_CARD_WIDTH + PADDING) - PADDING)) / 2;
        int gridStartY = HEADER_HEIGHT + 10;

        for (int i = 0; i < capes.size(); i++) {
            CapeData cape = capes.get(i);
            int col = i % COLUMNS;
            int row = i / COLUMNS;
            int cardX = gridStartX + col * (CAPE_CARD_WIDTH + PADDING);
            int cardY = gridStartY + row * (CAPE_CARD_HEIGHT + PADDING) - scrollOffset;

            if (cardY + CAPE_CARD_HEIGHT < HEADER_HEIGHT || cardY > this.height - 40) continue;

            boolean isEquipped = cape.getId().equals(CapeManager.getEquippedCapeId());
            boolean isHovered = mouseX >= cardX && mouseX <= cardX + CAPE_CARD_WIDTH
                    && mouseY >= cardY && mouseY <= cardY + CAPE_CARD_HEIGHT;

            int bgColor = isEquipped ? 0x8000FF00 : (isHovered ? 0x80666666 : 0x80333333);
            context.fill(cardX, cardY, cardX + CAPE_CARD_WIDTH, cardY + CAPE_CARD_HEIGHT, bgColor);

            int borderColor = isEquipped ? 0xFF00FF00 : 0xFF555555;
            context.fill(cardX, cardY, cardX + CAPE_CARD_WIDTH, cardY + 1, borderColor);
            context.fill(cardX, cardY + CAPE_CARD_HEIGHT - 1, cardX + CAPE_CARD_WIDTH, cardY + CAPE_CARD_HEIGHT, borderColor);
            context.fill(cardX, cardY, cardX + 1, cardY + CAPE_CARD_HEIGHT, borderColor);
            context.fill(cardX + CAPE_CARD_WIDTH - 1, cardY, cardX + CAPE_CARD_WIDTH, cardY + CAPE_CARD_HEIGHT, borderColor);

            Identifier previewTexture = cape.getTextureForTick(CapeManager.getTickCounter());
            try {
                context.drawTexture(
                        RenderLayer::getGuiTextured,
                        previewTexture,
                        cardX + 8, cardY + 5,
                        0f, 0f,
                        64, 32,
                        64, 32
                );
            } catch (Exception e) {
                context.fill(cardX + 8, cardY + 5, cardX + 72, cardY + 37, 0xFF222222);
            }

            String name = cape.getDisplayName();
            int maxWidth = CAPE_CARD_WIDTH - 4;
            if (this.textRenderer.getWidth(name) > maxWidth) {
                while (this.textRenderer.getWidth(name + "..") > maxWidth && name.length() > 1) {
                    name = name.substring(0, name.length() - 1);
                }
                name += "..";
            }
            context.drawCenteredTextWithShadow(this.textRenderer, Text.literal(name),
                    cardX + CAPE_CARD_WIDTH / 2, cardY + CAPE_CARD_HEIGHT - 22, 0xFFFFFF);

            context.drawCenteredTextWithShadow(this.textRenderer, Text.literal("1 EUR"),
                    cardX + CAPE_CARD_WIDTH / 2, cardY + CAPE_CARD_HEIGHT - 10, 0xFFD700);
        }

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0) {
            int gridStartX = (this.width - (COLUMNS * (CAPE_CARD_WIDTH + PADDING) - PADDING)) / 2;
            int gridStartY = HEADER_HEIGHT + 10;

            for (int i = 0; i < capes.size(); i++) {
                CapeData cape = capes.get(i);
                int col = i % COLUMNS;
                int row = i / COLUMNS;
                int cardX = gridStartX + col * (CAPE_CARD_WIDTH + PADDING);
                int cardY = gridStartY + row * (CAPE_CARD_HEIGHT + PADDING) - scrollOffset;

                if (mouseX >= cardX && mouseX <= cardX + CAPE_CARD_WIDTH
                        && mouseY >= cardY && mouseY <= cardY + CAPE_CARD_HEIGHT) {
                    if (cape.getId().equals(CapeManager.getEquippedCapeId())) {
                        CapeManager.unequipCape();
                    } else {
                        CapeManager.equipCape(cape.getId());
                    }
                    return true;
                }
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        int totalRows = (capes.size() + COLUMNS - 1) / COLUMNS;
        int maxScroll = Math.max(0, totalRows * (CAPE_CARD_HEIGHT + PADDING) - (this.height - HEADER_HEIGHT - 50));
        scrollOffset = Math.max(0, Math.min(maxScroll, scrollOffset - (int)(verticalAmount * 20)));
        return true;
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
