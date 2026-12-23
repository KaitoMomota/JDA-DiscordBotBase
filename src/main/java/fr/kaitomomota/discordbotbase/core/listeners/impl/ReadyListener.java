package fr.kaitomomota.discordbotbase.core.listeners.impl;

import fr.kaitomomota.discordbotbase.DiscordBot;
import net.dv8tion.jda.api.events.session.ReadyEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;

public class ReadyListener extends ListenerAdapter {

	@Override
	public void onReady(ReadyEvent event) {
		DiscordBot.getLogger().printInfo("Connected as " + event.getJDA().getSelfUser().getName() + " !");
		event.getJDA().updateCommands().addCommands(DiscordBot.getInstance().getCommandManager().getCommandsData()).queue(
				(commands) -> DiscordBot.getLogger().printInfo(commands.size() + " commands registered !"));
	}

}
