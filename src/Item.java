import java.time.LocalDate;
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

    public ArrayList<LocalDate> getAvailableTimes(){
        ArrayList<LocalDate> dates = new ArrayList<>();

        // Assumes (totalCopies / 4) reservation per day for item
        // 2 week look ahead
        int reserves = totalCopies / 4 + 1;
        
        LocalDate today = LocalDate.now();
        for (int i = 0; i < 7 * 2; i++) {
            LocalDate next = today.plusDays(i);
            
            int reserveCount = 0;
            for (Reservation res : reservations) {
                if(res.getRequestDate().equals(next)){
                    reserveCount++;
                }
            }

            if(reserves > reserveCount){
                dates.add(next);
            }
        }

        return dates;
    }

    /// IMPORTANT: only called by Loan.submitSelf()
    public void addLoan(Loan loan){
        loans.add(loan);
    }

    public void addReservation(Reservation reservation){
        reservations.add(reservation);
    }

    /// IMPORTANT: only called by Loan.removeSelf()
    public void removeLoan(Loan loan){
        loans.remove(loan);
    }

    public void removeReservation(Reservation reservation){
        reservations.remove(reservation);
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

    public Reservation getReservationOfMember(Member member){
        for (Reservation res : reservations) {
            Member mem = res.getOwner();
            if(mem == member){
                return res;
            }
        }

        return null;
    }

    public String getItemId() {
        return itemId;
    }

    public String getTitle() {
        return title;
    }
}
