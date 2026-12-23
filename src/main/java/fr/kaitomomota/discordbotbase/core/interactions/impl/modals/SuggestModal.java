package fr.kaitomomota.discordbotbase.core.interactions.impl.modals;

import java.util.List;

import fr.kaitomomota.discordbotbase.core.interactions.IInteraction;
import net.dv8tion.jda.api.components.checkbox.Checkbox;
import net.dv8tion.jda.api.components.container.Container;
import net.dv8tion.jda.api.components.label.Label;
import net.dv8tion.jda.api.components.section.Section;
import net.dv8tion.jda.api.components.selections.StringSelectMenu;
import net.dv8tion.jda.api.components.textdisplay.TextDisplay;
import net.dv8tion.jda.api.components.textinput.TextInput;
import net.dv8tion.jda.api.components.textinput.TextInputStyle;
import net.dv8tion.jda.api.components.thumbnail.Thumbnail;
import net.dv8tion.jda.api.entities.User;
import net.dv8tion.jda.api.events.interaction.ModalInteractionEvent;
import net.dv8tion.jda.api.modals.Modal;

public class SuggestModal implements IInteraction<ModalInteractionEvent> {

	private static final String ID = "suggest";

	public static Modal create() {
		StringSelectMenu topic = StringSelectMenu.create("topic")
				.addOption("Server", "Server")
				.addOption("Bot", "Bot")
				.addOption("Event", "Event")
				.build();
		TextInput title = TextInput.create("title", TextInputStyle.SHORT).setMaxLength(100).build();
		TextInput details = TextInput.create("details", TextInputStyle.PARAGRAPH).setMaxLength(1500).build();

		return Modal.create(ID, "New suggestion").addComponents(
				Label.of("Topic", topic),
				Label.of("Title", title),
				Label.of("Details", details),
				Label.of("Stay anonymous", "Your name will not be shown", Checkbox.of("anonymous"))).build();
	}

	public static Container createSuggestion(User author, String topic, String title, String details) {
		TextDisplay header = TextDisplay.of("### " + title + "\n-# " + topic + (author == null ? "" : " - by " + author.getEffectiveName()));
		TextDisplay content = TextDisplay.of(details);

		if (author == null) {
			return Container.of(header, content);
		}
		return Container.of(Section.of(Thumbnail.fromUrl(author.getEffectiveAvatarUrl()), header, content));
	}

	@Override
	public String getId() {
		return ID;
	}

	@Override
	public void execute(ModalInteractionEvent event, String data) {
		User author = event.getValue("anonymous").getAsBoolean() ? null : event.getUser();
		String topic = event.getValue("topic").getAsStringList().get(0);
		String title = event.getValue("title").getAsString();
		String details = event.getValue("details").getAsString();

		event.deferReply(true).queue();
		event.getChannel().sendMessageComponents(createSuggestion(author, topic, title, details)).useComponentsV2().setAllowedMentions(List.of()).queue(
				(message) -> event.getHook().sendMessage("Your suggestion has been sent !").queue(),
				(error) -> event.getHook().sendMessage("I could not send your suggestion !").queue());
	}

}
