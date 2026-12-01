package game;

import command.*;

import java.util.Scanner;
import java.util.function.Supplier;

public class Game {
    private CommandParser commandParser;
    private Scanner scanner;
    private Level currentLevel;
    private LevelRegistry levelRegistry;
    private boolean isRunning;

    public void setUp() {
        scanner = new Scanner(System.in);
        isRunning = true;

        initializeCommandParser();
        initializeLevelList();
    }

    private void initializeCommandParser() {
        commandParser = new CommandParser();
        commandParser.registerCommand(new HelpCommand(this, commandParser));
        commandParser.registerCommand(new LookCommand(this));
        commandParser.registerCommand(new PickUpCommand(this));
        commandParser.registerCommand(new InventoryCommand(this));
        commandParser.registerCommand(new DropCommand(this));
        commandParser.registerCommand(new TalkCommand(this));
        commandParser.registerCommand(new GiveCommand(this));
        commandParser.registerCommand(new UseCommand(this));
        commandParser.registerCommand(new MoveCommand(this));
        commandParser.registerCommand(new UnlockCommand(this));
        commandParser.registerCommand(new QuitCommand(this));
    }

    private void initializeLevelList() {
        levelRegistry = new LevelRegistry();

        levelRegistry.registerLevel("default", DefaultLevel::new, "Play Locked Out at the normal difficulty.");
    }

    public void play() {
        while (isRunning) {
            selectLevel();

            if (isRunning) {
                beginLevel();
            }
        }
    }

    private void selectLevel() {
        System.out.println("Welcome to Locked Out! Please select a level to start. Enter 'quit' to exit the game.");
        System.out.println(levelRegistry.levelList());

        while (true) {
            String input = getInput().strip().toLowerCase();
            Supplier<Level> levelSupplier = levelRegistry.getLevelSupplier(input);
            if (levelSupplier != null) {
                currentLevel = levelSupplier.get();
                currentLevel.initializeLevel();
                break;
            } else if (input.equals("quit")) {
                stop();
                break;
            } else {
                System.out.println("Please select a valid level.");
            }
        }
    }

    private void beginLevel() {
        currentLevel.start();

        while (!currentLevel.hasWon() && isRunning) {
            String input = getInput();
            CommandParseResult parseResult = commandParser.parse(input);
            switch (parseResult.status()) {
                case SUCCESS -> parseResult.command().ifPresent(command -> System.out.println(command.execute()));
                case WRONG_SYNTAX -> System.out.println("Wrong syntax. Type 'help' for more information.");
                case NOT_RECOGNIZED -> System.out.println("Command not recognized. Type 'help' for more information.");
            }
        }
    }

    private String getInput() {
        System.out.print("\n> ");
        return scanner.nextLine();
    }

    public Level getCurrentLevel() {
        return currentLevel;
    }

    public void stop() {
        isRunning = false;
    }
}
