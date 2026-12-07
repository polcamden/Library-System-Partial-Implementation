import java.util.ArrayList;

public class ReturnCart extends Cart {
    public ReturnCart(Member member) {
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
        
        // check if items are on loan for member
        ArrayList<Loan> loans = new ArrayList<>();
        for (Item item : items) {
            Loan loan = item.getLoanOfMember(member);

            if (loan != null) {
                loans.add(loan);
            }else{
                System.err.println("loan for user not found");
                return false;
            }
        }

        // remove loans foreach item
        for (Loan loan : loans) {
            loan.removeSelf();
        }

        return true;
    }
}
