package fr.kaitomomota.discordbotbase.core.interactions.impl.menus;

import java.util.List;
import java.util.stream.Collectors;

import fr.kaitomomota.discordbotbase.DiscordBot;
import fr.kaitomomota.discordbotbase.core.commands.ICommand;
import fr.kaitomomota.discordbotbase.core.commands.categories.Category;
import fr.kaitomomota.discordbotbase.core.consts.Consts;
import fr.kaitomomota.discordbotbase.core.interactions.IInteraction;
import net.dv8tion.jda.api.components.actionrow.ActionRow;
import net.dv8tion.jda.api.components.container.Container;
import net.dv8tion.jda.api.components.selections.StringSelectMenu;
import net.dv8tion.jda.api.components.separator.Separator;
import net.dv8tion.jda.api.components.textdisplay.TextDisplay;
import net.dv8tion.jda.api.events.interaction.component.StringSelectInteractionEvent;

public class HelpMenu implements IInteraction<StringSelectInteractionEvent> {

	private static final String ID = "help";
	private static final int COLOR = 0x5865F2;

	public static Container createHelp(Category category) {
		return Container.of(
				TextDisplay.of("## " + Consts.instance.botname + "\n### " + category.getTitle()),
				TextDisplay.of(getCommands(category).stream().map((command) -> "**/" + command.getName() + "**\n" + command.getDescription()).collect(Collectors.joining("\n"))),
				Separator.createDivider(Separator.Spacing.SMALL),
				ActionRow.of(createMenu(category)),
				TextDisplay.of("-# Made by " + String.join(", ", Consts.instance.authors))).withAccentColor(COLOR);
	}

	private static StringSelectMenu createMenu(Category selected) {
		StringSelectMenu.Builder menu = StringSelectMenu.create(ID);

		for (Category category : Category.values()) {
			if (!getCommands(category).isEmpty()) {
				menu.addOption(category.getTitle(), category.name());
			}
		}
		return menu.setDefaultValues(selected.name()).build();
	}

	private static List<ICommand> getCommands(Category category) {
		return DiscordBot.getInstance().getCommandManager().getCommands().stream().filter((command) -> command.getCategory() == category).toList();
	}

	@Override
	public String getId() {
		return ID;
	}

	@Override
	public void execute(StringSelectInteractionEvent event, String data) {
		event.editComponents(createHelp(Category.valueOf(event.getValues().get(0)))).useComponentsV2().queue();
	}

}
