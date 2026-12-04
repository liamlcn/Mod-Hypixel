package cn.flowerinsnow.greatscrollabletooltips.manager;

import cn.flowerinsnow.greatscrollabletooltips.util.Lazy;
import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;

@Environment(EnvType.CLIENT)
public class KeyBindingManager {
    private static final Lazy<KeyMapping.Category> CATEGORY = new Lazy<>(
        () -> KeyMapping.Category.register(Identifier.fromNamespaceAndPath("great-scrollable-tooltips", "name"))
    );

    public static final Lazy<KeyMapping> KEY_BINDING_SCROLL_UP = new Lazy<>(
        () -> new KeyMapping("great-scrollable-tooltips.key-binding.scroll-up", InputConstants.KEY_UP, CATEGORY.get())
    );
    public static final Lazy<KeyMapping> KEY_BINDING_SCROLL_LEFT = new Lazy<>(
        () -> new KeyMapping("great-scrollable-tooltips.key-binding.scroll-left", InputConstants.KEY_LEFT, CATEGORY.get())
    );
    public static final Lazy<KeyMapping> KEY_BINDING_SCROLL_DOWN = new Lazy<>(
        () -> new KeyMapping("great-scrollable-tooltips.key-binding.scroll-down", InputConstants.KEY_DOWN, CATEGORY.get())
    );
    public static final Lazy<KeyMapping> KEY_BINDING_SCROLL_RIGHT = new Lazy<>(
        () -> new KeyMapping("great-scrollable-tooltips.key-binding.scroll-right", InputConstants.KEY_RIGHT, CATEGORY.get())
    );

    public static void registerAll() {
        KeyMappingHelper.registerKeyMapping(KEY_BINDING_SCROLL_UP.get());
        KeyMappingHelper.registerKeyMapping(KEY_BINDING_SCROLL_LEFT.get());
        KeyMappingHelper.registerKeyMapping(KEY_BINDING_SCROLL_DOWN.get());
        KeyMappingHelper.registerKeyMapping(KEY_BINDING_SCROLL_RIGHT.get());
    }
}