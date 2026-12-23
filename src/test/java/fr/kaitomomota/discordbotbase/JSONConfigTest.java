package fr.kaitomomota.discordbotbase;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.io.IOException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import fr.kaitomomota.discordbotbase.api.data.JSONConfig;

class JSONConfigTest {

	@Test
	void configIsSavedAndLoaded(@TempDir File folder) throws IOException {
		File file = new File(folder, "config.json");
		JSONConfig config = new JSONConfig();

		config.token = "token";
		config.botname = "bot";
		config.authors = new String[] {"me"};
		config.register(file);
		assertTrue(JSONConfig.parseConfig(file).isValid());
		assertArrayEquals(config.authors, JSONConfig.parseConfig(file).authors);
	}

	@Test
	void emptyConfigIsNotValid() {
		assertFalse(new JSONConfig().isValid());
	}

}
