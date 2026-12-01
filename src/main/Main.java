import game.Game;

/**
 * The Main class acts as the entry point of the program.
 *
 * @author Quang Tung Ta, Abdullah Sajid
 */
public class Main {
    /**
     * The main method that creates and starts the game.
     *
     * @param args The command line arguments.
     */
    public static void main(String[] args) {
        Game game = new Game();
        game.setUp();
        game.play();
    }
}