package copypastechat.modid.mixin;

import java.util.List;

import org.spongepowered.asm.mixin.gen.Invoker;
import net.minecraft.client.multiplayer.chat.GuiMessage;
import net.minecraft.client.gui.components.ChatComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ChatComponent.class)
public interface ChatComponentAccessor {
    @Accessor("trimmedMessages")
    List<GuiMessage.Line> copypastechat$getTrimmedMessages();

    @Accessor("chatScrollbarPos")
    int copypastechat$getScrollbarPos();

    @Invoker("getScale")
    double copypastechat$invokeGetScale();

    @Invoker("getWidth")
    int copypastechat$invokeGetWidth();
}
