package fr.kaitomomota.discordbotbase.core.interactions.listeners;

import fr.kaitomomota.discordbotbase.DiscordBot;
import fr.kaitomomota.discordbotbase.core.interactions.InteractionManager;
import fr.kaitomomota.discordbotbase.core.interactions.finder.InteractionFinder;
import net.dv8tion.jda.api.events.interaction.ModalInteractionEvent;
import net.dv8tion.jda.api.events.interaction.component.ButtonInteractionEvent;
import net.dv8tion.jda.api.events.interaction.component.StringSelectInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;

public class InteractionListener extends ListenerAdapter {

	@Override
	public void onButtonInteraction(ButtonInteractionEvent event) {
		InteractionFinder.instance.findInteractionAndExecute(getManager().getButtons(), event.getComponentId(), event);
	}

	@Override
	public void onStringSelectInteraction(StringSelectInteractionEvent event) {
		InteractionFinder.instance.findInteractionAndExecute(getManager().getMenus(), event.getComponentId(), event);
	}

	@Override
	public void onModalInteraction(ModalInteractionEvent event) {
		InteractionFinder.instance.findInteractionAndExecute(getManager().getModals(), event.getModalId(), event);
	}

	private InteractionManager getManager() {
		return DiscordBot.getInstance().getInteractionManager();
	}

}
