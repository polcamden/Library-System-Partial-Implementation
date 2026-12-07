import java.util.ArrayList;

public class BorrowCart extends Cart {
    public BorrowCart(Member member) {
        super(member);
    }

    @Override
    public boolean confirm(){
        Member member = getMember();
        ArrayList<Item> items = getItems();

        if(items.isEmpty()){
            System.err.println("Cart is empty");
            return false;
        }

        // check if items are available for borrowing
        for (Item item : items) {
            int availableCopies = item.availableCopies();

            if(availableCopies <= 0){
                System.err.println("No available copies");
                return false;
            }
        }

        // create loans foreach item
        for (Item item : items) {
            Loan loan = new Loan(member, item);
            loan.submitSelf();
        }

        return true;
    }
}
