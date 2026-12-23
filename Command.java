package library.command;

/** COMMAND - Command. One request stored as an object. */
public interface Command {

    void execute();

    /** Returns and cancellations keep this default: the next member may already have the item. */
    default void undo() {
        throw new IllegalStateException("The last action cannot be undone");
    }
}
