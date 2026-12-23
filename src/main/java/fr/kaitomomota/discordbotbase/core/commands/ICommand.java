package fr.kaitomomota.discordbotbase.core.commands;

import java.util.List;

import fr.kaitomomota.discordbotbase.core.commands.categories.Category;
import net.dv8tion.jda.api.events.interaction.command.CommandAutoCompleteInteractionEvent;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.interactions.commands.build.OptionData;

public interface ICommand {

	public String getName();

	public String getDescription();

	public Category getCategory();

	public void execute(SlashCommandInteractionEvent event);

	public default List<OptionData> getOptions() {
		return List.of();
	}

	public default void autocomplete(CommandAutoCompleteInteractionEvent event) {
		event.replyChoices().queue();
	}

	public default boolean isUsableEverywhere() {
		return false;
	}

}
