package library.facade;

import java.time.LocalDate;
import java.util.List;
import library.observer.EventPublisher;
import library.observer.LibraryObserver;
import library.state.ItemType;
import library.state.LibraryItem;
import library.strategy.BorrowingPolicy;
import library.strategy.Member;

/** FACADE - Facade. One simple method for each library operation. Also the Model in MVC. */
public class LibraryFacade {

    private final Catalog catalog = new Catalog();
    private final MemberDirectory members = new MemberDirectory();
    private final LoanLedger loans = new LoanLedger();
    private final EventPublisher publisher = new EventPublisher();

    public void subscribe(LibraryObserver observer) {
        publisher.subscribe(observer);
    }

    public void addItem(String id, String title, ItemType type) {
        catalog.add(new LibraryItem(id, title, type));
    }

    public void addMember(String id, String name, BorrowingPolicy policy) {
        members.add(new Member(id, name, policy));
    }

    public void changePolicy(String memberId, BorrowingPolicy policy) {
        members.find(memberId).setPolicy(policy);
    }

    public void borrowItem(String memberId, String itemId) {
        Member member = members.find(memberId);
        LibraryItem item = catalog.find(itemId);
        BorrowingPolicy policy = member.getPolicy();

        checkType(member, item);
        if (loans.countFor(member) >= policy.maxLoans()) {
            throw new IllegalStateException(policy.name() + " limit is " + policy.maxLoans() + " loans");
        }
        item.borrow(member);
        LocalDate dueDate = LocalDate.now().plusDays(policy.loanDays());
        loans.add(new Loan(member, item, dueDate));
        publisher.publish(member, "borrowed " + item.getTitle() + ", due " + dueDate);
    }

    public void returnItem(String itemId) {
        LibraryItem item = catalog.find(itemId);
        item.giveBack();
        Loan loan = loans.remove(item);
        publisher.publish(loan.member(), "returned " + item.getTitle());
        announceHold(item, null);
    }

    public void reserveItem(String memberId, String itemId) {
        Member member = members.find(memberId);
        LibraryItem item = catalog.find(itemId);
        checkType(member, item);
        item.reserve(member);
        publisher.publish(member, "reserved " + item.getTitle());
    }

    public void cancelReservation(String memberId, String itemId) {
        Member member = members.find(memberId);
        LibraryItem item = catalog.find(itemId);
        Member heldBefore = item.heldFor();
        item.cancelReservation(member);
        publisher.publish(member, "cancelled the reservation of " + item.getTitle());
        announceHold(item, heldBefore);
    }

    public List<LibraryItem> searchItems(String word) {
        return catalog.search(word);
    }

    public List<Member> getMembers() {
        return members.all();
    }

    public List<Loan> getLoans() {
        return loans.all();
    }

    private void checkType(Member member, LibraryItem item) {
        if (!member.getPolicy().allows(item.getType())) {
            throw new IllegalStateException(
                    member.getPolicy().name() + " cannot borrow " + item.getType() + " items");
        }
    }

    /** Tells the first waiting member that the item is ready, if that member is new. */
    private void announceHold(LibraryItem item, Member heldBefore) {
        Member heldNow = item.heldFor();
        if (heldNow != null && heldNow != heldBefore) {
            publisher.publish(heldNow, "can now collect " + item.getTitle());
        }
    }
}
