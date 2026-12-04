package cn.flowerinsnow.greatscrollabletooltips.screen;

import cn.flowerinsnow.greatscrollabletooltips.config.GreatScrollableTooltipsConfig;
import java.math.BigDecimal;
import java.math.RoundingMode;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

@Environment(EnvType.CLIENT)
public class ConfigScreen extends Screen {
    private final Screen parent;
    private final GreatScrollableTooltipsConfig config;

    public ConfigScreen(Screen parent, GreatScrollableTooltipsConfig config) {
        super(Component.translatable("great-scrollable-tooltips.ui.title"));
        this.parent = parent;
        this.config = config;
    }

    @Override
    protected void init() {
        this.addRenderableWidget(
            Button.builder(
                Component.translatable(this.config.enable()
                    ? "great-scrollable-tooltips.ui.config.enable.true"
                    : "great-scrollable-tooltips.ui.config.enable.false"),
                button -> {
                    boolean enable = this.config.invertEnable();
                    this.config.save();
                    button.setMessage(Component.translatable(enable
                        ? "great-scrollable-tooltips.ui.config.enable.true"
                        : "great-scrollable-tooltips.ui.config.enable.false"));
                }
            )
            .pos(this.width / 2 - 100, this.height / 2 - 48)
            .size(200, 20)
            .build()
        );

        this.addRenderableWidget(
            Button.builder(
                Component.translatable(this.config.autoReset()
                    ? "great-scrollable-tooltips.ui.config.auto-reset.true"
                    : "great-scrollable-tooltips.ui.config.auto-reset.false"),
                button -> {
                    boolean autoReset = this.config.invertAutoReset();
                    this.config.save();
                    button.setMessage(Component.translatable(autoReset
                        ? "great-scrollable-tooltips.ui.config.auto-reset.true"
                        : "great-scrollable-tooltips.ui.config.auto-reset.false"));
                }
            )
            .tooltip(Tooltip.create(Component.translatable("great-scrollable-tooltips.ui.config.auto-reset.tooltip")))
            .pos(this.width / 2 - 100, this.height / 2 - 23)
            .size(200, 20)
            .build()
        );

        double initialSliderValue = new BigDecimal(this.config.sensitivity())
            .add(new BigDecimal(-1))
            .divide(new BigDecimal(99), 2, RoundingMode.UP)
            .doubleValue();

        this.addRenderableWidget(new AbstractSliderButton(
            this.width / 2 - 100,
            this.height / 2 + 2,
            200,
            20,
            Component.translatable("great-scrollable-tooltips.ui.config.sensitivity", this.config.sensitivity()),
            initialSliderValue
        ) {
            @Override
            protected void updateMessage() {
                int val = BigDecimal.valueOf(this.value)
                    .multiply(new BigDecimal(99))
                    .add(BigDecimal.ONE)
                    .setScale(0, RoundingMode.DOWN)
                    .intValue();
                this.setMessage(Component.translatable("great-scrollable-tooltips.ui.config.sensitivity", val));
            }

            @Override
            protected void applyValue() {
                int val = BigDecimal.valueOf(this.value)
                    .multiply(new BigDecimal(99))
                    .add(BigDecimal.ONE)
                    .setScale(0, RoundingMode.DOWN)
                    .intValue();
                ConfigScreen.this.config.sensitivity(val);
                ConfigScreen.this.config.save();
            }
        });

        this.addRenderableWidget(
            Button.builder(
                Component.translatable("great-scrollable-tooltips.ui.config.done"),
                button -> Minecraft.getInstance().gui.setScreen(this.parent)
            )
            .pos(this.width / 2 - 100, this.height / 2 + 27)
            .size(200, 20)
            .build()
        );
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        super.extractRenderState(graphics, mouseX, mouseY, partialTick);
        graphics.centeredText(this.font, Component.translatable("great-scrollable-tooltips.ui.title"), this.width / 2, 20, 0xFFFFFFFF);
}
}