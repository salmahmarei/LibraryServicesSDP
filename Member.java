package library.strategy;

/** STRATEGY - Context. Holds the policy that applies to this member. */
public class Member {

    private final String id;
    private final String name;
    private BorrowingPolicy policy;

    public Member(String id, String name, BorrowingPolicy policy) {
        this.id = id;
        this.name = name;
        this.policy = policy;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BorrowingPolicy getPolicy() {
        return policy;
    }

    public void setPolicy(BorrowingPolicy policy) {
        this.policy = policy;
    }
}
