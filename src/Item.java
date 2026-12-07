import java.util.ArrayList;

public class Item {
    private String itemId;
    private String title;
    private String author;
    private String itemType;
    private String description;
    private String isbn;
    private int totalCopies;

    private ArrayList<Loan> loans;
    private ArrayList<Reservation> reservations;

    public Item(String author, String description, String isbn, String itemId, String itemType, String title, int totalCopies) {
        this.author = author;
        this.description = description;
        this.isbn = isbn;
        this.itemId = itemId;
        this.itemType = itemType;
        this.title = title;
        this.totalCopies = totalCopies;

        loans = new ArrayList<>();
        reservations = new ArrayList<>();
    }

    public int availableCopies(){
        return totalCopies - loans.size() - reservations.size();
    }

    /// IMPORTANT: only called by Loan.submitSelf()
    public void addLoan(Loan loan){
        loans.add(loan);
    }

    /// IMPORTANT: only called by Loan.removeSelf()
    public void removeLoan(Loan loan){
        loans.remove(loan);
    }

    public Loan getLoanOfMember(Member member){
        for (Loan loan : loans) {
            Member mem = loan.getOwner();
            if(mem == member){
                return loan;
            }
        }

        return null;
    }

    public String getItemId() {
        return itemId;
    }
}
