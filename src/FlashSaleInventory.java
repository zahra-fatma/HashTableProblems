import java.util.*;

public class FlashSaleInventory {

    private HashMap<String, Integer> stock = new HashMap<>();
    private LinkedHashMap<Integer, String> waitingList = new LinkedHashMap<>();

    public FlashSaleInventory() {
        stock.put("IPHONE15_256GB", 100);
    }

    public synchronized void purchaseItem(String productId, int userId) {

        int current = stock.getOrDefault(productId, 0);

        if (current > 0) {
            stock.put(productId, current - 1);
            System.out.println("Purchase success. Remaining: " + (current - 1));
        } else {
            waitingList.put(userId, productId);
            System.out.println("Added to waiting list.");
        }
    }

    public int checkStock(String productId) {
        return stock.getOrDefault(productId, 0);
    }

    public static void main(String[] args) {

        FlashSaleInventory inventory = new FlashSaleInventory();

        System.out.println(inventory.checkStock("IPHONE15_256GB"));

        inventory.purchaseItem("IPHONE15_256GB", 101);
        inventory.purchaseItem("IPHONE15_256GB", 102);
    }
}