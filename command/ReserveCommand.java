package library.command;

import library.facade.LibraryFacade;

/** COMMAND - Concrete Command. */
public record ReserveCommand(LibraryFacade library, String memberId, String itemId) implements Command {

    @Override
    public void execute() {
        library.reserveItem(memberId, itemId);
    }

    @Override
    public void undo() {
        library.cancelReservation(memberId, itemId);
    }
}
