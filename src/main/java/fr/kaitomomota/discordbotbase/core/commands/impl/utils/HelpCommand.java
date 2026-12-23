package fr.kaitomomota.discordbotbase.core.commands.impl.utils;

import java.util.List;

import fr.kaitomomota.discordbotbase.DiscordBot;
import fr.kaitomomota.discordbotbase.core.commands.ICommand;
import fr.kaitomomota.discordbotbase.core.commands.categories.Category;
import fr.kaitomomota.discordbotbase.core.commands.finder.CommandFinder;
import fr.kaitomomota.discordbotbase.core.interactions.impl.menus.HelpMenu;
import net.dv8tion.jda.api.events.interaction.command.CommandAutoCompleteInteractionEvent;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.interactions.commands.OptionMapping;
import net.dv8tion.jda.api.interactions.commands.OptionType;
import net.dv8tion.jda.api.interactions.commands.build.OptionData;

public class HelpCommand implements ICommand {

	private static final int MAX_CHOICES = 25;

	@Override
	public String getName() {
		return "help";
	}

	@Override
	public String getDescription() {
		return "Show the commands of the bot";
	}

	@Override
	public Category getCategory() {
		return Category.UTILS;
	}

	@Override
	public List<OptionData> getOptions() {
		return List.of(new OptionData(OptionType.STRING, "command", "The command you want to know more about", false, true));
	}

	@Override
	public void execute(SlashCommandInteractionEvent event) {
		String name = event.getOption("command", OptionMapping::getAsString);
		ICommand command = name == null ? this : CommandFinder.instance.findCommand(name);

		if (command == null) {
			event.reply("This command does not exist !").setEphemeral(true).queue();
			return;
		}
		event.replyComponents(HelpMenu.createHelp(command.getCategory())).useComponentsV2().setEphemeral(true).queue();
	}

	@Override
	public void autocomplete(CommandAutoCompleteInteractionEvent event) {
		String typed = event.getFocusedOption().getValue().toLowerCase();

		event.replyChoiceStrings(DiscordBot.getInstance().getCommandManager().getCommands().stream().map(ICommand::getName).filter((name) -> name.contains(typed)).limit(MAX_CHOICES).toList()).queue();
	}

	@Override
	public boolean isUsableEverywhere() {
		return true;
	}

}
