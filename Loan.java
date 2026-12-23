package library.facade;

import java.time.LocalDate;
import library.state.LibraryItem;
import library.strategy.Member;

public record Loan(Member member, LibraryItem item, LocalDate dueDate) {
}
