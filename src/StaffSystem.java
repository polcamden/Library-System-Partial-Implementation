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
            System.out.println("Borrow Cart Started");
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
            System.out.println("Return Cart Started");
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
            System.out.println("Item " + item.getTitle() + " added");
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
            String n = cart.getClass().getName();
            System.out.println(
                "Items " + 
                n.substring(0, Math.max(0, n.length() - 4)) +
                "ed"
            );

            cart = null;
        }else{
            System.err.println("Could not submit cart");
        }
    }

    public void addItemToCatalog(
        String title, 
        String author, 
        String itemType, 
        String description, 
        String ISBN, 
        int totalCopies){

    }

    public void stockItemInCatalog(String itemID, int quatity){

    }

    public void removeItemFromCatalog(String itemID){

    }
}
