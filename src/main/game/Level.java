package game;

public abstract class Level {
    protected boolean hasWon;
    protected Player player;

    public Level() {
        hasWon = false;
    }

    public abstract void initializeLevel();

    public abstract void start();

    protected void win() {
        hasWon = true;
    }

    public Player getPlayer() {
        return player;
    }

    public boolean hasWon() {
        return hasWon;
    }
}
