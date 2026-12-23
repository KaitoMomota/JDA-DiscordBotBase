package fr.kaitomomota.discordbotbase.core.listeners;

import java.util.ArrayList;
import java.util.List;

import fr.kaitomomota.discordbotbase.core.commands.listeners.CommandListener;
import fr.kaitomomota.discordbotbase.core.interactions.listeners.InteractionListener;
import fr.kaitomomota.discordbotbase.core.listeners.impl.ReadyListener;
import net.dv8tion.jda.api.hooks.ListenerAdapter;

public class ListenerManager {

	private final List<ListenerAdapter> listeners = new ArrayList<>();

	public void registerListeners() {
		listeners.add(new CommandListener());
		listeners.add(new InteractionListener());
		listeners.add(new ReadyListener());
	}

	public List<ListenerAdapter> getListeners() {
		return listeners;
	}

}
