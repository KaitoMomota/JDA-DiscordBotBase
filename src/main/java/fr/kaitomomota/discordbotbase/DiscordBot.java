package fr.kaitomomota.discordbotbase;

import java.io.File;
import java.io.IOException;

import fr.kaitomomota.discordbotbase.api.data.JSONConfig;
import fr.kaitomomota.discordbotbase.api.logger.Logger;
import fr.kaitomomota.discordbotbase.core.commands.CommandManager;
import fr.kaitomomota.discordbotbase.core.consts.Consts;
import fr.kaitomomota.discordbotbase.core.interactions.InteractionManager;
import fr.kaitomomota.discordbotbase.core.listeners.ListenerManager;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.exceptions.InvalidTokenException;

public class DiscordBot {

	private static DiscordBot instance;
	private static final Logger logger = new Logger();

	private JDA jda;

	private final CommandManager commandManager = new CommandManager();
	private final InteractionManager interactionManager = new InteractionManager();
	private final ListenerManager listenerManager = new ListenerManager();

	public static void main(String[] args) {
		new DiscordBot().launchBot();
	}

	public DiscordBot() {
		instance = this;
		commandManager.registerCommands();
		interactionManager.registerInteractions();
		listenerManager.registerListeners();
	}

	public void launchBot() {
		JSONConfig config = loadConfig(new File("config.json"));

		if (config == null) {
			return;
		}
		Consts.instance.authors = config.authors;
		Consts.instance.botname = config.botname;

		JDABuilder bot = JDABuilder.createLight(config.token);

		listenerManager.getListeners().forEach((listener) -> bot.addEventListeners(listener));
		try {
			jda = bot.build();
		} catch (InvalidTokenException | IllegalArgumentException e) {
			logger.printError("The specified token is invalid, aborting..");
		}
	}

	private JSONConfig loadConfig(File file) {
		if (!file.exists()) {
			createConfig(file);
			return null;
		}
		try {
			JSONConfig config = JSONConfig.parseConfig(file);

			if (config.isValid()) {
				return config;
			}
			logger.printError("config.json needs a token, a botname and at least one author, aborting..");
		} catch (IOException e) {
			logger.printError("Error while parsing config.json, aborting..");
		}
		return null;
	}

	private void createConfig(File file) {
		JSONConfig config = new JSONConfig();

		config.authors = new String[] {"KaitoMomota"};
		config.token = "INSERT THE TOKEN OF YOUR BOT HERE";
		config.botname = "INSERT THE NAME OF YOUR BOT HERE";
		try {
			config.register(file);
			logger.printInfo("config.json has been created, fill it with the informations of your bot, then restart me !");
		} catch (IOException e) {
			logger.printError("Error while creating config.json, aborting..");
		}
	}

	public static DiscordBot getInstance() {
		return instance;
	}

	public static Logger getLogger() {
		return logger;
	}

	public JDA getJDA() {
		return jda;
	}

	public CommandManager getCommandManager() {
		return commandManager;
	}

	public InteractionManager getInteractionManager() {
		return interactionManager;
	}

}
