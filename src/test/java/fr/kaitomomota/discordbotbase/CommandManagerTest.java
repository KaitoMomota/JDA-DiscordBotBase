package fr.kaitomomota.discordbotbase;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import fr.kaitomomota.discordbotbase.core.commands.finder.CommandFinder;
import net.dv8tion.jda.api.interactions.InteractionContextType;
import net.dv8tion.jda.api.interactions.commands.DefaultMemberPermissions;
import net.dv8tion.jda.api.interactions.commands.build.CommandData;

class CommandManagerTest {

	private DiscordBot bot;

	@BeforeEach
	void createBot() {
		bot = new DiscordBot();
	}

	@Test
	void everyCommandHasItsOwnName() {
		List<CommandData> data = bot.getCommandManager().getCommandsData();

		assertEquals(6, data.size());
		assertEquals(data.size(), data.stream().map(CommandData::getName).distinct().count());
	}

	@Test
	void categoryGivesThePermissions() {
		assertEquals(DefaultMemberPermissions.ENABLED, find("hey").getDefaultPermissions());
		assertEquals(8192L, find("clear").getDefaultPermissions().getPermissionsRaw());
	}

	@Test
	void onlySomeCommandsAreUsableEverywhere() {
		assertEquals(InteractionContextType.ALL, find("hey").getContexts());
		assertEquals(Set.of(InteractionContextType.GUILD), find("clear").getContexts());
	}

	@Test
	void finderReturnsTheRightCommand() {
		assertEquals("poll", CommandFinder.instance.findCommand("poll").getName());
		assertNotNull(CommandFinder.instance.findUserCommand("Show avatar"));
		assertNull(CommandFinder.instance.findCommand("unknown"));
	}

	private CommandData find(String name) {
		return bot.getCommandManager().getCommandsData().stream().filter((data) -> data.getName().equals(name)).findFirst().orElseThrow();
	}

}
