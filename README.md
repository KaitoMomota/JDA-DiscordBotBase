# JDA-DiscordBotBase

Hey ! This is my base to make Discord bots in Java, with [JDA](https://github.com/discord-jda/JDA).

The goal is to add new commands really fast. Each command is its own class: you write it, you add one line, and it's on Discord. The boring part is already done, so you start with a good base and only code what your bot does.

I wrote it in 2020, when every bot had its own prefix and you typed `!help` everywhere. Discord changed a lot since then, so I came back to it and moved everything to JDA 6: slash commands, buttons, menus, forms, polls...

Clone it, put your token, and you have a bot that already answers you 😄

## Try it

You need Java 17 or newer, and a bot from the [Discord developer portal](https://discord.com/developers/applications).

```sh
./gradlew shadowJar
java -jar build/libs/JDA-DiscordBotBase-2.0-all.jar
```

Just want to see it running ? Take the jar in the [releases](https://github.com/KaitoMomota/JDA-DiscordBotBase/releases) and start it with `java -jar`.

The first time, the bot creates a `config.json` and stops. Put your token in it, start again, and say `/hey` to your bot !

(Keep your `config.json` for you: with your token, anyone can control your bot. Git already ignores it.)

## Commands already inside

The base comes with a few commands. They are examples, each one shows something different that Discord can do:

| Command | What it does | What you can learn from it |
| --- | --- | --- |
| `/hey` | The bot says hello, and your friends can say hello to you with the button | Buttons |
| `/poll` | Creates a real Discord poll, to finally decide what you eat tonight | Options and polls |
| `/help` | Shows all the commands, with a menu to change the category | Autocomplete, menus and the new message design |
| `/suggest` | Opens a form to send an idea in the channel, anonymous if you are shy | Forms |
| `/clear` | Deletes the last messages of the channel, for the moderators only | Permissions |
| `Show avatar` | Right click on someone, then Apps, to see their avatar in big. Yes, bots can do that ! | Right click commands |

You don't need them ? Delete the class and its line in `CommandManager`, and the command is gone. `/hey`, `/help` and `/suggest` also have a line in `InteractionManager` for their button, menu or form. The tests use some of these commands, so update them too.

## Your first command

```java
public class PingCommand implements ICommand {

	@Override
	public String getName() {
		return "ping";
	}

	@Override
	public String getDescription() {
		return "Show the ping of the bot";
	}

	@Override
	public Category getCategory() {
		return Category.UTILS;
	}

	@Override
	public void execute(SlashCommandInteractionEvent event) {
		event.reply(event.getJDA().getGatewayPing() + " ms").queue();
	}

}
```

Add `commands.add(new PingCommand());` in `CommandManager`, restart the bot, and `/ping` is on your server.

The category also chooses who can use the command: `MOD` is for people who can manage messages, `ADMIN` is for administrators.

For a button, a menu or a form, it's the same idea with `IInteraction` and `InteractionManager`. `HeyButton` is the easiest one to start with.

Now, code !

## Author

**Kaito Momota** - [GitHub](https://github.com/KaitoMomota)

## License

Do whatever you want with it, you don't even need to put my name. See [LICENSE](LICENSE).
