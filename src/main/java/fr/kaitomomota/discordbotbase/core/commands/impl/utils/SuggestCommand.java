package fr.kaitomomota.discordbotbase.core.commands.impl.utils;

import fr.kaitomomota.discordbotbase.core.commands.ICommand;
import fr.kaitomomota.discordbotbase.core.commands.categories.Category;
import fr.kaitomomota.discordbotbase.core.interactions.impl.modals.SuggestModal;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;

public class SuggestCommand implements ICommand {

	@Override
	public String getName() {
		return "suggest";
	}

	@Override
	public String getDescription() {
		return "Send a suggestion in this channel";
	}

	@Override
	public Category getCategory() {
		return Category.UTILS;
	}

	@Override
	public void execute(SlashCommandInteractionEvent event) {
		if (!event.getGuildChannel().canTalk()) {
			event.reply("I can't talk in this channel !").setEphemeral(true).queue();
			return;
		}
		event.replyModal(SuggestModal.create()).queue();
	}

}
