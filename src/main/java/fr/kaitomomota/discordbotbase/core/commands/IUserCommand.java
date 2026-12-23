package fr.kaitomomota.discordbotbase.core.commands;

import net.dv8tion.jda.api.events.interaction.command.UserContextInteractionEvent;

public interface IUserCommand {

	public String getName();

	public void execute(UserContextInteractionEvent event);

}
