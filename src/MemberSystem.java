import java.time.LocalDate;
import java.util.ArrayList;

public class MemberSystem {
    public ArrayList<Item> searchItem(String keyword){
        return null;
    }

    public Item selectItem(String itemID){
        return null;
    }

    public ArrayList<LocalDate> startReserveItem(String itemID){
        Item item = Catalog.getInstance().getItemByID(itemID);

        if(item == null){
            System.err.println("Item not found");
            return null;
        }

        ArrayList<LocalDate> avalibility = item.getAvailableTimes();
        
        return avalibility;
    }

    public void ReserveItem(String memberID, String itemID, LocalDate timePeriod){
        Member mem = MemberManager.getInstance().getMemberByID(memberID);
        Item item = Catalog.getInstance().getItemByID(itemID);

        if(mem == null || item == null){
            System.err.println("member or item not found");
            return;
        }

        Reservation reservation = new Reservation(mem, item, timePeriod);
        reservation.submitSelf();
        System.out.println("Reservation added for " + item.getTitle() + " for " + timePeriod);
    }

    public ArrayList<Loan> getMyLoans(String memberID){
        return null;
    }

    public ArrayList<Reservation> getMyReservation(String memberID){
        return null;
    }
}
