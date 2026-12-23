package fr.kaitomomota.discordbotbase.api.data;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JSONConfig {

	public String token;
	public String botname;
	public String[] authors;

	public void register(File target) throws IOException {
		new ObjectMapper().writerWithDefaultPrettyPrinter().writeValue(target, this);
	}

	public static JSONConfig parseConfig(File target) throws IOException {
		return new ObjectMapper().readValue(target, JSONConfig.class);
	}

	@JsonIgnore
	public boolean isValid() {
		return token != null && !token.isBlank() && botname != null && authors != null && authors.length > 0;
	}

}
