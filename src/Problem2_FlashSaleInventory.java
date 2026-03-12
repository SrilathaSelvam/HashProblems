import java.util.*;

public class Problem2_FlashSaleInventory {

    HashMap<String, Integer> stock = new HashMap<>();
    Queue<Integer> waitingList = new LinkedList<>();

    public synchronized String purchaseItem(String product, int userId) {

        int available = stock.getOrDefault(product, 0);

        if (available > 0) {
            stock.put(product, available - 1);
            return "Purchase successful. Remaining: " + (available - 1);
        } else {
            waitingList.add(userId);
            return "Added to waiting list. Position: " + waitingList.size();
        }
    }

    public static void main(String[] args) {

        Problem2_FlashSaleInventory inv = new Problem2_FlashSaleInventory();
        inv.stock.put("IPHONE15", 2);

        System.out.println(inv.purchaseItem("IPHONE15", 1));
        System.out.println(inv.purchaseItem("IPHONE15", 2));
        System.out.println(inv.purchaseItem("IPHONE15", 3));
    }
}