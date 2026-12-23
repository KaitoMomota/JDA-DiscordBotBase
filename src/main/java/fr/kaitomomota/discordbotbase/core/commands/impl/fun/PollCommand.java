package fr.kaitomomota.discordbotbase.core.commands.impl.fun;

import java.time.Duration;
import java.util.List;

import fr.kaitomomota.discordbotbase.core.commands.ICommand;
import fr.kaitomomota.discordbotbase.core.commands.categories.Category;
import net.dv8tion.jda.api.entities.messages.MessagePoll;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.interactions.commands.OptionMapping;
import net.dv8tion.jda.api.interactions.commands.OptionType;
import net.dv8tion.jda.api.interactions.commands.build.OptionData;
import net.dv8tion.jda.api.utils.messages.MessagePollBuilder;

public class PollCommand implements ICommand {

	private static final int DEFAULT_HOURS = 24;

	@Override
	public String getName() {
		return "poll";
	}

	@Override
	public String getDescription() {
		return "Create a poll";
	}

	@Override
	public Category getCategory() {
		return Category.FUN;
	}

	@Override
	public List<OptionData> getOptions() {
		return List.of(
				new OptionData(OptionType.STRING, "question", "The question to ask", true).setMaxLength(MessagePoll.MAX_QUESTION_TEXT_LENGTH),
				createAnswer("answer1", true),
				createAnswer("answer2", true),
				createAnswer("answer3", false),
				createAnswer("answer4", false),
				new OptionData(OptionType.INTEGER, "hours", "How long the poll stays open").setRequiredRange(1, MessagePoll.MAX_DURATION_HOURS));
	}

	@Override
	public void execute(SlashCommandInteractionEvent event) {
		MessagePollBuilder poll = new MessagePollBuilder(event.getOption("question", OptionMapping::getAsString))
				.setDuration(Duration.ofHours(event.getOption("hours", DEFAULT_HOURS, OptionMapping::getAsInt)));

		event.getOptions().stream().filter((option) -> option.getName().startsWith("answer")).forEach((option) -> poll.addAnswer(option.getAsString()));
		event.replyPoll(poll.build()).queue();
	}

	private OptionData createAnswer(String name, boolean required) {
		return new OptionData(OptionType.STRING, name, "A possible answer", required).setMaxLength(MessagePoll.MAX_ANSWER_TEXT_LENGTH);
	}

}
