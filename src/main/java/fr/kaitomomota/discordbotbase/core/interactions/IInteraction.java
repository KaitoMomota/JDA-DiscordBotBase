package fr.kaitomomota.discordbotbase.core.interactions;

import net.dv8tion.jda.api.events.interaction.GenericInteractionCreateEvent;

public interface IInteraction<T extends GenericInteractionCreateEvent> {

	public String getId();

	public void execute(T event, String data);

}
