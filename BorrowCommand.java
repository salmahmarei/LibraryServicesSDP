package library.command;

import library.facade.LibraryFacade;

/** COMMAND - Concrete Command. */
public record BorrowCommand(LibraryFacade library, String memberId, String itemId) implements Command {

    @Override
    public void execute() {
        library.borrowItem(memberId, itemId);
    }

    @Override
    public void undo() {
        library.returnItem(itemId);
    }
}
