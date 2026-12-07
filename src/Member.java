
import java.util.ArrayList;

public class Member {
    private String memberId;
    private String name;
    private String email;

    private ArrayList<Loan> loans;
    private ArrayList<Reservation> reservations;

    public Member(String email, String memberId, String name) {
        this.memberId = memberId;
        this.name = name;
        this.email = email;

        loans = new ArrayList<>();
        reservations = new ArrayList<>();
    }

    public void addLoan(Loan loan){
        loans.add(loan);
    }

    public void addReservation(Reservation reservation){
        reservations.add(reservation);
    }

    public void removeLoan(Loan loan){
        loans.remove(loan);
    }

    public void removeReservation(Reservation reservation){
        reservations.remove(reservation);
    }

    public String getMemberId() {
        return memberId;
    }
}
