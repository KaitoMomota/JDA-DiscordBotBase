package fr.kaitomomota.discordbotbase.core.interactions;

import java.util.ArrayList;
import java.util.List;

import fr.kaitomomota.discordbotbase.core.interactions.impl.buttons.HeyButton;
import fr.kaitomomota.discordbotbase.core.interactions.impl.menus.HelpMenu;
import fr.kaitomomota.discordbotbase.core.interactions.impl.modals.SuggestModal;
import net.dv8tion.jda.api.events.interaction.ModalInteractionEvent;
import net.dv8tion.jda.api.events.interaction.component.ButtonInteractionEvent;
import net.dv8tion.jda.api.events.interaction.component.StringSelectInteractionEvent;

public class InteractionManager {

	private final List<IInteraction<ButtonInteractionEvent>> buttons = new ArrayList<>();
	private final List<IInteraction<StringSelectInteractionEvent>> menus = new ArrayList<>();
	private final List<IInteraction<ModalInteractionEvent>> modals = new ArrayList<>();

	public void registerInteractions() {
		buttons.add(new HeyButton());
		menus.add(new HelpMenu());
		modals.add(new SuggestModal());
	}

	public List<IInteraction<ButtonInteractionEvent>> getButtons() {
		return buttons;
	}

	public List<IInteraction<StringSelectInteractionEvent>> getMenus() {
		return menus;
	}

	public List<IInteraction<ModalInteractionEvent>> getModals() {
		return modals;
	}

}
