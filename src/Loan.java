import java.time.*;
import java.util.concurrent.ThreadLocalRandom;

public class Loan {
    private Member owner;
    private Item item;

    private String loanID;

    private LocalDate borrowDate;
    private LocalDate dueDate;

    private final int DUE_IN_DAYS = 7;

    public Loan(Member owner, Item item) {
        this.owner = owner;
        this.item = item;

        this.loanID = ThreadLocalRandom.current().nextInt() + "";

        this.borrowDate = LocalDate.now();
        this.dueDate = borrowDate.plusDays(DUE_IN_DAYS);
    }

    public boolean isOverdue(){
        return LocalDate.now().isAfter(dueDate);
    }

    public void removeSelf(){
        item.removeLoan(this);
        owner.removeLoan(this);
    }

    public void submitSelf(){
        item.addLoan(this);
        owner.addLoan(this);
    }

    public Member getOwner() {
        return owner;
    }
}
