
import java.util.ArrayList;

public class Catalog {
    private static Catalog instance;
    ArrayList<Item> items = new ArrayList<>();

    public static Catalog getInstance(){
        if(instance == null){
            instance = new Catalog();
        }

        return instance;
    }

    public Item getItemByID(String itemID){
        for (int i = 0; i < items.size(); i++) {
            Item item = items.get(i);

            if(item.getItemId().equals(itemID)){
                return item;
            }
        }

        return null;
    }

    public void addItem(Item item){
        items.add(item);
    }

    public static void resetInstance() {
        instance = null;
    }
}
