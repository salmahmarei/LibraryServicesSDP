package library.mvc;

import library.command.BorrowCommand;
import library.command.CancelCommand;
import library.command.Command;
import library.command.CommandInvoker;
import library.command.ReserveCommand;
import library.command.ReturnCommand;
import library.facade.LibraryFacade;
import library.observer.ActivityLog;
import library.observer.MemberNotices;
import library.state.ItemType;
import library.strategy.BorrowingPolicy;
import library.strategy.FacultyPolicy;
import library.strategy.StudentPolicy;

/** MVC - Controller. Turns user actions into model calls and tells the view what to show. */
public class LibraryController {

    private final LibraryFacade library;
    private final ConsoleView view;
    private final CommandInvoker invoker = new CommandInvoker();
    private final MemberNotices notices = new MemberNotices();
    private final ActivityLog log = new ActivityLog();

    public LibraryController(LibraryFacade library, ConsoleView view) {
        this.library = library;
        this.view = view;
        library.subscribe(notices);
        library.subscribe(log);
    }

    public void addItem(String id, String title, ItemType type) {
        attempt("Add item " + id, () -> library.addItem(id, title, type));
    }

    public void addMember(String id, String name, BorrowingPolicy policy) {
        attempt("Add " + policy.name() + " " + id, () -> library.addMember(id, name, policy));
    }

    public void changePolicy(String memberId, BorrowingPolicy policy) {
        attempt("Change " + memberId + " to " + policy.name(),
                () -> library.changePolicy(memberId, policy));
    }

    public void borrow(String memberId, String itemId) {
        run(memberId + " borrows " + itemId, new BorrowCommand(library, memberId, itemId));
    }

    public void giveBack(String itemId) {
        run("Return " + itemId, new ReturnCommand(library, itemId));
    }

    public void reserve(String memberId, String itemId) {
        run(memberId + " reserves " + itemId, new ReserveCommand(library, memberId, itemId));
    }

    public void cancel(String memberId, String itemId) {
        run(memberId + " cancels " + itemId, new CancelCommand(library, memberId, itemId));
    }

    public void undo() {
        attempt("Undo", invoker::undoLast);
    }

    public void showItems(String word) {
        view.showItems(library.searchItems(word));
    }

    public void showMembers() {
        view.showMembers(library.getMembers(), library.getLoans());
    }

    public void showLoans() {
        view.showLoans(library.getLoans());
    }

    public void showNotices(String memberId) {
        view.showList("Notices for " + memberId, notices.of(memberId));
    }

    public void showLog() {
        view.showList("Activity log", log.getEntries());
    }

    /** The interactive menu. */
    public void runMenu() {
        while (true) {
            view.show("""

                    1 Search items   2 Add item      3 Add member   4 Change member type
                    5 Borrow         6 Return        7 Reserve      8 Cancel reservation
                    9 Loans         10 Notices      11 Log         12 Undo
                   13 Members        0 Exit""");
            switch (view.ask("Choice")) {
                case "1" -> showItems(view.ask("Word in title (empty for all)"));
                case "2" -> addItem(view.ask("Item ID"), view.ask("Title"), askType());
                case "3" -> addMember(view.ask("Member ID"), view.ask("Name"), askPolicy());
                case "4" -> changePolicy(view.ask("Member ID"), askPolicy());
                case "5" -> borrow(view.ask("Member ID"), view.ask("Item ID"));
                case "6" -> giveBack(view.ask("Item ID"));
                case "7" -> reserve(view.ask("Member ID"), view.ask("Item ID"));
                case "8" -> cancel(view.ask("Member ID"), view.ask("Item ID"));
                case "9" -> showLoans();
                case "10" -> showNotices(view.ask("Member ID"));
                case "11" -> showLog();
                case "12" -> undo();
                case "13" -> showMembers();
                case "0" -> {
                    return;
                }
                default -> view.show("Unknown choice");
            }
        }
    }

    private ItemType askType() {
        return view.ask("Reference item? (y/n)").equals("y") ? ItemType.REFERENCE : ItemType.BOOK;
    }

    private BorrowingPolicy askPolicy() {
        return view.ask("Faculty? (y/n)").equals("y") ? new FacultyPolicy() : new StudentPolicy();
    }

    private void run(String name, Command command) {
        attempt(name, () -> invoker.run(command));
    }

    /** Runs an action and shows whether it worked. */
    private void attempt(String name, Runnable action) {
        try {
            action.run();
            view.show(name + " -> OK");
        } catch (IllegalStateException e) {
            view.show(name + " -> REJECTED: " + e.getMessage());
        }
    }
}
