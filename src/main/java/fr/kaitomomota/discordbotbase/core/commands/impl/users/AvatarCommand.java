package fr.kaitomomota.discordbotbase.core.commands.impl.users;

import fr.kaitomomota.discordbotbase.core.commands.IUserCommand;
import net.dv8tion.jda.api.components.actionrow.ActionRow;
import net.dv8tion.jda.api.components.buttons.Button;
import net.dv8tion.jda.api.components.container.Container;
import net.dv8tion.jda.api.components.mediagallery.MediaGallery;
import net.dv8tion.jda.api.components.mediagallery.MediaGalleryItem;
import net.dv8tion.jda.api.components.textdisplay.TextDisplay;
import net.dv8tion.jda.api.entities.User;
import net.dv8tion.jda.api.events.interaction.command.UserContextInteractionEvent;

public class AvatarCommand implements IUserCommand {

	private static final int SIZE = 1024;

	@Override
	public String getName() {
		return "Show avatar";
	}

	@Override
	public void execute(UserContextInteractionEvent event) {
		event.replyComponents(createAvatar(event.getTarget())).useComponentsV2().setEphemeral(true).queue();
	}

	public static Container createAvatar(User user) {
		String url = user.getEffectiveAvatar().getUrl(SIZE);

		return Container.of(
				TextDisplay.of("### " + user.getEffectiveName()),
				MediaGallery.of(MediaGalleryItem.fromUrl(url)),
				ActionRow.of(Button.link(url, "Open")));
	}

}
