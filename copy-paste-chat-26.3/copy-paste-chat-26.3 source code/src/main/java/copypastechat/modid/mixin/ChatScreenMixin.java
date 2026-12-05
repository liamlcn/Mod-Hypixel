package copypastechat.modid.mixin;

import copypastechat.modid.client.ChatCopier;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.input.MouseButtonEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ChatScreen.class)
public abstract class ChatScreenMixin {
	/** 0 = clic gauche, 1 = clic droit. */
	private static final int COPY_BUTTON = 1;

	// On injecte à la FIN : si le jeu a déjà traité le clic (lien, commande
	// cliquable...), il renvoie true et on ne touche à rien.
	@Inject(method = "mouseClicked", at = @At("HEAD"), cancellable = true)
    private void copypastechat$copyOnClick(MouseButtonEvent event, boolean doubleClick, CallbackInfoReturnable<Boolean> cir) {
        if (event.button() == COPY_BUTTON && ChatCopier.tryCopy(event.x(), event.y())) {
            cir.setReturnValue(true);
        }
    }
}
