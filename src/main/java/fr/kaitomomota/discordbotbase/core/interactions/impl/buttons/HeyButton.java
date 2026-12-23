package fr.kaitomomota.discordbotbase.core.interactions.impl.buttons;

import fr.kaitomomota.discordbotbase.core.interactions.IInteraction;
import net.dv8tion.jda.api.components.buttons.Button;
import net.dv8tion.jda.api.entities.User;
import net.dv8tion.jda.api.events.interaction.component.ButtonInteractionEvent;

public class HeyButton implements IInteraction<ButtonInteractionEvent> {

	private static final String ID = "hey";

	public static Button create(User user) {
		return Button.primary(ID + ":" + user.getId(), "Say hello too");
	}

	@Override
	public String getId() {
		return ID;
	}

	@Override
	public void execute(ButtonInteractionEvent event, String data) {
		event.reply(event.getUser().getAsMention() + " says hello to <@" + data + "> !").queue();
	}

}
