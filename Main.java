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

        // Members
        controller.addMember("M1", "Mona", new StudentPolicy());
        controller.addMember("M2", "Omar", new StudentPolicy());
        controller.addMember("M3", "Hala", new FacultyPolicy());

        // Books
        controller.addItem("B1", "Design Patterns", ItemType.BOOK);
        controller.addItem("B2", "Clean Code", ItemType.BOOK);
        controller.addItem("R1", "English Dictionary", ItemType.REFERENCE);
        controller.showItems("");

        // The user chooses what to do until they enter 0
        controller.runMenu();
        view.show("Goodbye!");
    }
}
