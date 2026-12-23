package fr.kaitomomota.discordbotbase.core.commands;

import java.util.ArrayList;
import java.util.List;

import fr.kaitomomota.discordbotbase.core.commands.categories.Category;
import fr.kaitomomota.discordbotbase.core.commands.impl.fun.HeyCommand;
import fr.kaitomomota.discordbotbase.core.commands.impl.fun.PollCommand;
import fr.kaitomomota.discordbotbase.core.commands.impl.mod.ClearCommand;
import fr.kaitomomota.discordbotbase.core.commands.impl.users.AvatarCommand;
import fr.kaitomomota.discordbotbase.core.commands.impl.utils.HelpCommand;
import fr.kaitomomota.discordbotbase.core.commands.impl.utils.SuggestCommand;
import net.dv8tion.jda.api.interactions.InteractionContextType;
import net.dv8tion.jda.api.interactions.IntegrationType;
import net.dv8tion.jda.api.interactions.commands.build.CommandData;
import net.dv8tion.jda.api.interactions.commands.build.Commands;

public class CommandManager {

	private final List<ICommand> commands = new ArrayList<>();
	private final List<IUserCommand> userCommands = new ArrayList<>();

	public void registerCommands() {
		commands.add(new HeyCommand());
		commands.add(new PollCommand());

		commands.add(new HelpCommand());
		commands.add(new SuggestCommand());

		commands.add(new ClearCommand());

		userCommands.add(new AvatarCommand());
	}

	public List<ICommand> getCommands() {
		return commands;
	}

	public List<IUserCommand> getUserCommands() {
		return userCommands;
	}

	public List<CommandData> getCommandsData() {
		List<CommandData> data = new ArrayList<>();

		commands.forEach((command) -> data.add(createData(command)));
		userCommands.forEach((command) -> data.add(Commands.user(command.getName())
				.setIntegrationTypes(IntegrationType.ALL)
				.setContexts(InteractionContextType.ALL)));
		return data;
	}

	private CommandData createData(ICommand command) {
		CommandData data = Commands.slash(command.getName(), command.getDescription())
				.addOptions(command.getOptions())
				.setDefaultPermissions(command.getCategory().getPermissions())
				.setNSFW(command.getCategory() == Category.NSFW);

		if (command.isUsableEverywhere()) {
			return data.setIntegrationTypes(IntegrationType.ALL).setContexts(InteractionContextType.ALL);
		}
		return data.setContexts(InteractionContextType.GUILD);
	}

}
