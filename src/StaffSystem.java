public class StaffSystem {
    private Cart cart;

    public void startNewBorrow(String memberID){
        if(cart == null){
            Member member = MemberManager.getInstance().getMemberByID(memberID);
            if(member == null){
                System.err.println("Member could not be found");
                return;
            }

            cart = new BorrowCart(member);
        }else{
            System.err.println("A cart is already open");
        }
    }

    public void startNewReturn(String memberID){
        if(cart == null){
            Member member = MemberManager.getInstance().getMemberByID(memberID);
            if(member == null){
                System.err.println("Member could not be found");
                return;
            }

            cart = new ReturnCart(member);
        }else{
            System.err.println("A cart is already open");
        }
    }

    public void addItemToCart(String itemID){
        if(cart == null){
            System.err.println("A cart needs to be started");
            return;
        }

        Catalog inst = Catalog.getInstance();

        Item item = inst.getItemByID(itemID);
        
        if(item != null){
            cart.addItem(item);
        }else{
            System.err.println("Item not found in catalog");
        }
    }

    public void ConfirmCart(){
        if(cart == null){
            System.err.println("A cart needs to be started");
            return;
        }

        boolean result = cart.confirm();

        if(result){
            cart = null;
        }else{
            System.err.println("Could not submit cart");
        }
    }
}
