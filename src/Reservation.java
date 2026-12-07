
import java.time.LocalDate;
import java.util.concurrent.ThreadLocalRandom;

public class Reservation {
    private Member owner;
    private Item item;

    private String reservationID;
    private LocalDate requestDate;
    private LocalDate timePeriod;

    public Reservation(Member member, Item item, LocalDate timePeriod) {
        this.owner = member;
        this.item = item;

        this.reservationID = ThreadLocalRandom.current().nextInt() + "";
        this.requestDate = LocalDate.now();
        this.timePeriod = timePeriod;
    }

    public void submitSelf(){
        item.addReservation(this);
        owner.addReservation(this);
    }

    public void removeSelf(){
        item.removeReservation(this);
        owner.removeReservation(this);
    }

    public LocalDate getRequestDate(){
        return requestDate;
    }

    public Member getOwner(){
        return owner;
    }
}
