package library.command;

import java.util.ArrayDeque;
import java.util.Deque;

/** COMMAND - Invoker. Runs commands and remembers them, so the last one can be undone. */
public class CommandInvoker {

    private final Deque<Command> history = new ArrayDeque<>();

    public void run(Command command) {
        command.execute();
        history.push(command);
    }

    public void undoLast() {
        if (history.isEmpty()) {
            throw new IllegalStateException("There is nothing to undo");
        }
        history.peek().undo();
        history.pop();
    }
}
