package fr.kaitomomota.discordbotbase.core.commands.impl.fun;

import fr.kaitomomota.discordbotbase.core.commands.ICommand;
import fr.kaitomomota.discordbotbase.core.commands.categories.Category;
import fr.kaitomomota.discordbotbase.core.interactions.impl.buttons.HeyButton;
import net.dv8tion.jda.api.components.actionrow.ActionRow;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;

public class HeyCommand implements ICommand {

	@Override
	public String getName() {
		return "hey";
	}

	@Override
	public String getDescription() {
		return "Say hello to the bot";
	}

	@Override
	public Category getCategory() {
		return Category.FUN;
	}

	@Override
	public void execute(SlashCommandInteractionEvent event) {
		event.reply("Hello you !").addComponents(ActionRow.of(HeyButton.create(event.getUser()))).queue();
	}

	@Override
	public boolean isUsableEverywhere() {
		return true;
	}

}
