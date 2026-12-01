package game;

/**
 * A functional interface representing an operation that performs some side effect without accepting any arguments or
 * returning any results.
 *
 * @author Quang Tung Ta
 */
@FunctionalInterface
public interface SideEffect {
    /**
     * Executes the side effect.
     */
    void execute();
}
