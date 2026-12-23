package fr.kaitomomota.discordbotbase.api.logger;

import org.slf4j.LoggerFactory;

public class Logger {

	private final org.slf4j.Logger logger = LoggerFactory.getLogger("DiscordBot");

	public void printInfo(String message) {
		logger.info(message);
	}

	public void printError(String message) {
		logger.error(message);
	}

	public void printError(String message, Throwable error) {
		logger.error(message, error);
	}

}
