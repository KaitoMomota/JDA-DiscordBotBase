package fr.kaitomomota.discordbotbase.core.commands.listeners;

import fr.kaitomomota.discordbotbase.core.commands.ICommand;
import fr.kaitomomota.discordbotbase.core.commands.IUserCommand;
import fr.kaitomomota.discordbotbase.core.commands.finder.CommandFinder;
import net.dv8tion.jda.api.events.interaction.command.CommandAutoCompleteInteractionEvent;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.events.interaction.command.UserContextInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;

public class CommandListener extends ListenerAdapter {

	@Override
	public void onSlashCommandInteraction(SlashCommandInteractionEvent event) {
		ICommand command = CommandFinder.instance.findCommand(event.getName());

		if (command != null) {
			command.execute(event);
		}
	}

	@Override
	public void onCommandAutoCompleteInteraction(CommandAutoCompleteInteractionEvent event) {
		ICommand command = CommandFinder.instance.findCommand(event.getName());

		if (command != null) {
			command.autocomplete(event);
		}
	}

	@Override
	public void onUserContextInteraction(UserContextInteractionEvent event) {
		IUserCommand command = CommandFinder.instance.findUserCommand(event.getName());

		if (command != null) {
			command.execute(event);
		}
	}

}
