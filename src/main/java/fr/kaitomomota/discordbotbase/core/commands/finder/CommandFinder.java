package fr.kaitomomota.discordbotbase.core.commands.finder;

import fr.kaitomomota.discordbotbase.DiscordBot;
import fr.kaitomomota.discordbotbase.core.commands.ICommand;
import fr.kaitomomota.discordbotbase.core.commands.IUserCommand;

public class CommandFinder {

	public static CommandFinder instance = new CommandFinder();

	public ICommand findCommand(String name) {
		return DiscordBot.getInstance().getCommandManager().getCommands().stream().filter((command) -> command.getName().equals(name)).findFirst().orElse(null);
	}

	public IUserCommand findUserCommand(String name) {
		return DiscordBot.getInstance().getCommandManager().getUserCommands().stream().filter((command) -> command.getName().equals(name)).findFirst().orElse(null);
	}

}
