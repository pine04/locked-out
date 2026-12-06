package game;

import command.*;

import java.util.Scanner;
import java.util.function.Supplier;

/**
 * A top-level class that represents the game itself. It is responsible for collecting user inputs and handling them to
 * the command parsers. It also allows the player to select a level from a list of registered levels.
 *
 * @author Quang Tung Ta, Abdullah Sajid
 */
public class Game {
    /**
     * The command parser is responsible for taking in the raw user input and parsing it into a command.
     */
    private CommandParser commandParser;
    /**
     * This is where the user input is read from.
     */
    private Scanner scanner;
    /**
     * The currently running level.
     */
    private Level currentLevel;
    /**
     * The level registry stores the registered levels.
     */
    private LevelRegistry levelRegistry;
    /**
     * Whether the game is still running.
     */
    private boolean isRunning;

    /**
     * Sets up the game, including the command parser and level registry.
     */
    public void setUp() {
        scanner = new Scanner(System.in);
        isRunning = true;

        initializeCommandParser();
        initializeLevelList();
    }

    /**
     * Initializes the command parser and registers commands.
     */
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

    /**
     * Initializes the level registry and registers levels.
     */
    private void initializeLevelList() {
        levelRegistry = new LevelRegistry();

        levelRegistry.registerLevel("Default", DefaultLevel::new, "Play Locked Out at the normal difficulty.");
    }

    /**
     * Begins the game. The player first has to select a level before the game can be played.
     */
    public void play() {
        while (isRunning) {
            selectLevel();

            if (isRunning) {
                beginLevel();
            }
        }
    }

    /**
     * Prompts the player to select a level from the level registry.
     */
    private void selectLevel() {
        System.out.println("-".repeat(20));
        System.out.println("Welcome to Locked Out! Please select a level to start. Enter 'quit' to exit the game.\n");
        System.out.println(levelRegistry.levelList());

        while (true) {
            String input = getInput().strip();
            Supplier<Level> levelSupplier = levelRegistry.getLevelSupplier(input);
            if (levelSupplier != null) {
                System.out.printf("Selected level: %s.%n%n", input);
                currentLevel = levelSupplier.get();
                currentLevel.initializeLevel();
                break;
            } else if (input.equalsIgnoreCase("quit")) {
                stop();
                break;
            } else {
                System.out.println("Please select a valid level.");
            }
        }
    }

    /**
     * Begins the selected level. Once the level begins, the game will read and handle commands entered by the player
     * until the level is completed.
     */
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

    /**
     * Gets the user input from the command line.
     *
     * @return The user input as a string.
     */
    private String getInput() {
        System.out.print("\n> ");
        return scanner.nextLine();
    }

    /**
     * Returns the currently running level.
     *
     * @return The currently running level.
     */
    public Level getCurrentLevel() {
        return currentLevel;
    }

    /**
     * Stops the game.
     */
    public void stop() {
        isRunning = false;
    }
}
