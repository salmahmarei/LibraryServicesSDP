package library;

import library.facade.LibraryFacade;
import library.mvc.ConsoleView;
import library.mvc.LibraryController;
import library.state.ItemType;
import library.strategy.FacultyPolicy;
import library.strategy.StudentPolicy;

public class Main {

    public static void main(String[] args) {
        ConsoleView view = new ConsoleView();
        LibraryController controller = new LibraryController(new LibraryFacade(), view);

        view.show("--- 1. Sample data (MVC, Facade)");
        controller.addMember("M1", "Mona", new StudentPolicy());
        controller.addMember("M2", "Omar", new StudentPolicy());
        controller.addMember("M3", "Hala", new FacultyPolicy());
        controller.addMember("M4", "Youssef", new StudentPolicy());
        controller.addMember("M5", "Nadia", new FacultyPolicy());
        controller.addItem("B1", "Design Patterns", ItemType.BOOK);
        controller.addItem("B2", "Clean Code", ItemType.BOOK);
        controller.addItem("B3", "Refactoring", ItemType.BOOK);
        controller.addItem("B4", "Head First Java", ItemType.BOOK);
        controller.addItem("R1", "English Dictionary", ItemType.REFERENCE);
        controller.addItem("R2", "World Atlas", ItemType.REFERENCE);
        controller.showMembers();
        controller.showItems("");

        if (view.ask("Run the demo? (y/n)").equals("n")) {
            controller.runMenu();
        } else {
            runDemo(controller, view);
        }
    }

    private static void runDemo(LibraryController controller, ConsoleView view) {
        view.show("\n--- 2. The same book under two policies (Strategy)");
        controller.borrow("M1", "B1");
        controller.showLoans();
        controller.giveBack("B1");
        controller.borrow("M3", "B1");
        controller.showLoans();

        view.show("\n--- 3. Changing a policy while running (Strategy)");
        controller.borrow("M2", "R1");
        controller.changePolicy("M2", new FacultyPolicy());
        controller.borrow("M2", "R1");

        view.show("\n--- 4. Invalid operations (State)");
        controller.borrow("M1", "B1");
        controller.giveBack("B2");
        controller.reserve("M1", "B2");

        view.show("\n--- 5. Reserve, return and hold (State)");
        controller.reserve("M1", "B1");
        controller.reserve("M1", "B1");
        controller.reserve("M2", "B1");
        controller.giveBack("B1");
        controller.showItems("design");
        controller.borrow("M2", "B1");
        controller.cancel("M1", "B1");
        controller.borrow("M2", "B1");

        view.show("\n--- 6. Undo (Command)");
        controller.borrow("M1", "B2");
        controller.undo();
        controller.giveBack("B1");
        controller.undo();

        view.show("\n--- 7. Two reactions to the same events (Observer)");
        controller.showNotices("M1");
        controller.showNotices("M2");
        controller.showLog();

        view.show("\n--- 8. Final state");
        controller.showMembers();
        controller.showItems("");
        controller.showLoans();
    }
}
