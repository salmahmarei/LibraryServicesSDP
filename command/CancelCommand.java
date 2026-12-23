package library.command;

import library.facade.LibraryFacade;

/** COMMAND - Concrete Command. */
public record CancelCommand(LibraryFacade library, String memberId, String itemId) implements Command {

    @Override
    public void execute() {
        library.cancelReservation(memberId, itemId);
    }
}
