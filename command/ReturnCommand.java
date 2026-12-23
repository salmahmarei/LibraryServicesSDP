package library.command;

import library.facade.LibraryFacade;

/** COMMAND - Concrete Command. */
public record ReturnCommand(LibraryFacade library, String itemId) implements Command {

    @Override
    public void execute() {
        library.returnItem(itemId);
    }
}
