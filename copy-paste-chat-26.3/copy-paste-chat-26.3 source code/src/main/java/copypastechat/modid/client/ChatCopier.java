package copypastechat.modid.client;

import java.util.List;
import copypastechat.modid.mixin.ChatComponentAccessor;
import net.minecraft.client.multiplayer.chat.GuiMessage;
import net.minecraft.client.multiplayer.chat.GuiMessage;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;

/** Retrouve le message du chat situé sous la souris et le copie dans le presse-papiers. */
public final class ChatCopier {
	private ChatCopier() {}

	/**
	 * @param mouseX position X de la souris (coordonnées GUI)
	 * @param mouseY position Y de la souris (coordonnées GUI)
	 * @return true si un message a été copié (le clic est alors consommé)
	 */
	public static boolean tryCopy(double mouseX, double mouseY) {
    Minecraft mc = Minecraft.getInstance();
    if (mc.player != null) {
        mc.player.sendOverlayMessage(Component.literal("Clic droit détecté à X=" + (int)mouseX + " Y=" + (int)mouseY));
    }
    ChatComponent chat = mc.gui.hud.getChat();
    if (chat == null) {
        return false;
    }

    int index = lineIndexAt(mc, chat, mouseX, mouseY);
    if (index < 0) {
        return false;
    }

    String text = messageTextAt((ChatComponentAccessor) chat, index);
    if (text == null || text.isEmpty()) {
        return false;
    }

    mc.keyboardHandler.setClipboard(text);
    if (mc.player != null) {
        mc.player.sendOverlayMessage(Component.literal("Message copié !"));
    }
    return true;
}

	/** Même géométrie que le rendu vanilla du chat. Retourne -1 si la souris n'est sur aucune ligne. */
	private static int lineIndexAt(Minecraft mc, ChatComponent chat, double mouseX, double mouseY) {
		ChatComponentAccessor acc = (ChatComponentAccessor) chat;
		List<GuiMessage.Line> lines = acc.copypastechat$getTrimmedMessages();

		double scale = acc.copypastechat$invokeGetScale();
		double chatX = (mouseX - 4.0) / scale;
		double lineHeight = 9.0 * (mc.options.chatLineSpacing().get() + 1.0);
		double chatY = (mc.getWindow().getGuiScaledHeight() - mouseY - 40.0) / scale / lineHeight;

		if (chatX < 0.0 || chatX > Math.floor(acc.copypastechat$invokeGetWidth()) || chatY < 0.0) {
			return -1;
		}
		int visible = Math.min(chat.getLinesPerPage(), lines.size());
		if (chatY >= visible) {
			return -1;
		}
		int index = (int) Math.floor(chatY) + acc.copypastechat$getScrollbarPos();
		return index >= 0 && index < lines.size() ? index : -1;
	}

	/**
	 * Reconstitue le message complet (toutes ses lignes) à partir d'une ligne.
	 * La liste est triée du plus récent (0) au plus ancien ; {@code endOfEntry}
	 * est vrai sur la dernière ligne d'un message, donc celle d'index le plus bas.
	 */
	private static String messageTextAt(ChatComponentAccessor acc, int index) {
		List<GuiMessage.Line> lines = acc.copypastechat$getTrimmedMessages();

		int first = index; // première ligne du message (index le plus haut)
		while (first + 1 < lines.size() && !lines.get(first + 1).endOfEntry()) {
			first++;
		}
		int last = index; // dernière ligne du message (index le plus bas)
		while (last > 0 && !lines.get(last).endOfEntry()) {
			last--;
		}

		StringBuilder sb = new StringBuilder();
		for (int i = first; i >= last; i--) {
			String part = plain(lines.get(i).content());
			// Les lignes de continuation sont indentées d'un espace par le jeu.
			if (i != first && part.startsWith(" ")) {
				part = part.substring(1);
			}
			sb.append(part);
		}
		return sb.toString().strip();
	}

	private static String plain(FormattedCharSequence seq) {
		StringBuilder sb = new StringBuilder();
		seq.accept((pos, style, codePoint) -> {
			sb.appendCodePoint(codePoint);
			return true;
		});
		return sb.toString();
	}
}
