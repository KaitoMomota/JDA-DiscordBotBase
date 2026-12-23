package fr.kaitomomota.discordbotbase.core.commands.impl.mod;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import fr.kaitomomota.discordbotbase.core.commands.ICommand;
import fr.kaitomomota.discordbotbase.core.commands.categories.Category;
import net.dv8tion.jda.api.Permission;
import net.dv8tion.jda.api.entities.channel.middleman.GuildMessageChannel;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.interactions.commands.OptionMapping;
import net.dv8tion.jda.api.interactions.commands.OptionType;
import net.dv8tion.jda.api.interactions.commands.build.OptionData;

public class ClearCommand implements ICommand {

	@Override
	public String getName() {
		return "clear";
	}

	@Override
	public String getDescription() {
		return "Delete the last messages of the channel";
	}

	@Override
	public Category getCategory() {
		return Category.MOD;
	}

	@Override
	public List<OptionData> getOptions() {
		return List.of(new OptionData(OptionType.INTEGER, "amount", "How many messages to delete", true).setRequiredRange(1, 100));
	}

	@Override
	public void execute(SlashCommandInteractionEvent event) {
		GuildMessageChannel channel = event.getGuildChannel();
		int amount = event.getOption("amount", OptionMapping::getAsInt);

		if (!event.getGuild().getSelfMember().hasPermission(channel, Permission.VIEW_CHANNEL, Permission.MESSAGE_MANAGE, Permission.MESSAGE_HISTORY)) {
			event.reply("I don't have the permission to delete messages here !").setEphemeral(true).queue();
			return;
		}
		event.deferReply(true).queue();
		channel.getIterableHistory().takeAsync(amount)
				.thenCompose((messages) -> CompletableFuture.allOf(channel.purgeMessages(messages).toArray(new CompletableFuture[0])).thenApply((done) -> messages.size()))
				.whenComplete((count, error) -> event.getHook().sendMessage(error == null ? count + (count == 1 ? " message" : " messages") + " deleted !" : "I could not delete all the messages !").queue());
	}

}
