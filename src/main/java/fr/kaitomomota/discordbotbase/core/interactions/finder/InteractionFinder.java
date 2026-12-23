package fr.kaitomomota.discordbotbase.core.interactions.finder;

import java.util.List;

import fr.kaitomomota.discordbotbase.core.interactions.IInteraction;
import net.dv8tion.jda.api.events.interaction.GenericInteractionCreateEvent;

public class InteractionFinder {

	public static InteractionFinder instance = new InteractionFinder();

	public <T extends GenericInteractionCreateEvent> void findInteractionAndExecute(List<IInteraction<T>> interactions, String customId, T event) {
		String[] split = customId.split(":", 2);
		String data = split.length == 2 ? split[1] : "";

		interactions.stream().filter((interaction) -> interaction.getId().equals(split[0])).findFirst().ifPresent((interaction) -> interaction.execute(event, data));
	}

}
