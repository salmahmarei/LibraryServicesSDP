package library.mvc;

import java.util.List;
import java.util.Scanner;
import library.facade.Loan;
import library.state.LibraryItem;
import library.strategy.Member;

/** MVC - View. All printing and reading is here. */
public class ConsoleView {

    private final Scanner input = new Scanner(System.in);

    public void show(String message) {
        System.out.println(message);
    }

    public void showItems(List<LibraryItem> items) {
        System.out.println("Catalog:");
        for (LibraryItem item : items) {
            List<String> waiting = item.getWaitingList().stream().map(Member::getName).toList();
            System.out.printf("  %s  %-20s %-10s %-10s waiting: %s%n", item.getId(),
                    item.getTitle(), item.getType(), item.getStatus(), waiting);
        }
    }

    public void showMembers(List<Member> members, List<Loan> loans) {
        System.out.println("Members:");
        for (Member member : members) {
            long onLoan = loans.stream().filter(l -> l.member() == member).count();
            System.out.printf("  %s  %-8s %-8s loans: %d of %d%n", member.getId(), member.getName(),
                    member.getPolicy().name(), onLoan, member.getPolicy().maxLoans());
        }
    }

    public void showLoans(List<Loan> loans) {
        System.out.println("Loans:");
        for (Loan loan : loans) {
            System.out.printf("  %s  %-20s %-6s due %s%n", loan.item().getId(),
                    loan.item().getTitle(), loan.member().getName(), loan.dueDate());
        }
    }

    public void showList(String heading, List<String> lines) {
        System.out.println(heading + ":");
        lines.forEach(line -> System.out.println("  " + line));
    }

    /** Returns "0" when there is no more input. */
    public String ask(String question) {
        System.out.print(question + ": ");
        return input.hasNextLine() ? input.nextLine().trim() : "0";
    }
}
