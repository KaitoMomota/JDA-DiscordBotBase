package fr.kaitomomota.discordbotbase.core.commands.categories;

import net.dv8tion.jda.api.Permission;
import net.dv8tion.jda.api.interactions.commands.DefaultMemberPermissions;

public enum Category {

	FUN("Fun", DefaultMemberPermissions.ENABLED),
	UTILS("Utils", DefaultMemberPermissions.ENABLED),
	MOD("Moderation", DefaultMemberPermissions.enabledFor(Permission.MESSAGE_MANAGE)),
	ADMIN("Admin", DefaultMemberPermissions.DISABLED),
	NSFW("NSFW", DefaultMemberPermissions.ENABLED);

	private final String title;
	private final DefaultMemberPermissions permissions;

	Category(String title, DefaultMemberPermissions permissions) {
		this.title = title;
		this.permissions = permissions;
	}

	public String getTitle() {
		return title;
	}

	public DefaultMemberPermissions getPermissions() {
		return permissions;
	}

}
