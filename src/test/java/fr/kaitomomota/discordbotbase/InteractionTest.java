package fr.kaitomomota.discordbotbase;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.RETURNS_DEEP_STUBS;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import fr.kaitomomota.discordbotbase.core.commands.categories.Category;
import fr.kaitomomota.discordbotbase.core.commands.impl.users.AvatarCommand;
import fr.kaitomomota.discordbotbase.core.commands.listeners.CommandListener;
import fr.kaitomomota.discordbotbase.core.interactions.impl.menus.HelpMenu;
import fr.kaitomomota.discordbotbase.core.interactions.impl.modals.SuggestModal;
import fr.kaitomomota.discordbotbase.core.interactions.listeners.InteractionListener;
import net.dv8tion.jda.api.components.MessageTopLevelComponent;
import net.dv8tion.jda.api.entities.User;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.events.interaction.component.ButtonInteractionEvent;
import net.dv8tion.jda.api.utils.messages.MessageCreateBuilder;

class InteractionTest {

	private static final String AVATAR = "https://cdn.discordapp.com/embed/avatars/0.png";

	private final User user = mock(User.class, RETURNS_DEEP_STUBS);

	@BeforeEach
	void createBot() {
		new DiscordBot();
		when(user.getId()).thenReturn("42");
		when(user.getEffectiveName()).thenReturn("Kaito");
		when(user.getAsMention()).thenReturn("<@42>");
		when(user.getEffectiveAvatarUrl()).thenReturn(AVATAR);
		when(user.getEffectiveAvatar().getUrl(1024)).thenReturn(AVATAR);
	}

	@Test
	void messagesAreValid() {
		assertDoesNotThrow(() -> toJson(HelpMenu.createHelp(Category.FUN)));
		assertDoesNotThrow(() -> toJson(HelpMenu.createHelp(Category.UTILS)));
		assertDoesNotThrow(() -> toJson(HelpMenu.createHelp(Category.MOD)));
		assertDoesNotThrow(() -> toJson(AvatarCommand.createAvatar(user)));
		assertDoesNotThrow(SuggestModal::create);
	}

	@Test
	void anonymousSuggestionHidesTheAuthor() {
		assertTrue(toJson(SuggestModal.createSuggestion(user, "Bot", "Title", "Details")).contains("Kaito"));
		assertFalse(toJson(SuggestModal.createSuggestion(null, "Bot", "Title", "Details")).contains("Kaito"));
	}

	@Test
	void slashCommandIsExecuted() {
		SlashCommandInteractionEvent event = mock(SlashCommandInteractionEvent.class, RETURNS_DEEP_STUBS);

		when(event.getName()).thenReturn("hey");
		when(event.getUser()).thenReturn(user);
		new CommandListener().onSlashCommandInteraction(event);
		verify(event).reply("Hello you !");
	}

	@Test
	void buttonReceivesItsData() {
		ButtonInteractionEvent event = mock(ButtonInteractionEvent.class, RETURNS_DEEP_STUBS);

		when(event.getComponentId()).thenReturn("hey:7");
		when(event.getUser()).thenReturn(user);
		new InteractionListener().onButtonInteraction(event);
		verify(event).reply("<@42> says hello to <@7> !");
	}

	@Test
	void unknownButtonIsIgnored() {
		ButtonInteractionEvent event = mock(ButtonInteractionEvent.class, RETURNS_DEEP_STUBS);

		when(event.getComponentId()).thenReturn("unknown");
		new InteractionListener().onButtonInteraction(event);
		verify(event, never()).reply(anyString());
	}

	private String toJson(MessageTopLevelComponent component) {
		return new MessageCreateBuilder().useComponentsV2().setComponents(component).build().toData().toString();
	}

}
