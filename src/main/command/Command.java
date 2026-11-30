package command;

import game.Game;

public abstract class Command {
    protected final Game game;

    public Command(Game game) {
        this.game = game;
    }

    public abstract String getSyntax();

    public abstract String getDescription();

    public final CommandParseStatus tryParse(String userInput) {
        String cleanInput = preProcess(userInput);
        return parse(cleanInput);
    }

    public abstract String execute();

    private String preProcess(String userInput) {
        return userInput.trim().toLowerCase().replaceAll("\\s+", " ");
    }

    protected abstract CommandParseStatus parse(String userInput);
}
