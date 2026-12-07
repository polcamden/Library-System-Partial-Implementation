
import java.util.ArrayList;

public abstract class Cart {
    private Member member;
    private ArrayList<Item> items;

    public Cart(Member member) {
        this.member = member;
        items = new ArrayList<Item>();
    }
    public void addItem(Item item){
        items.add(item);
    }
    public abstract boolean confirm();
    
    public Member getMember() {
        return member;
    }
    public ArrayList<Item> getItems() {
        return items;
    }
}
