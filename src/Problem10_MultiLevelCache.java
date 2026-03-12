import java.util.*;

public class Problem10_MultiLevelCache {

    HashMap<String, String> L1 = new HashMap<>();
    HashMap<String, String> L2 = new HashMap<>();
    HashMap<String, String> L3 = new HashMap<>();

    public String getVideo(String id) {

        if (L1.containsKey(id))
            return "L1 Cache";

        if (L2.containsKey(id)) {
            L1.put(id, L2.get(id));
            return "L2 Cache";
        }

        if (L3.containsKey(id)) {
            L2.put(id, L3.get(id));
            return "L3 Cache";
        }

        return "Not Found";
    }

    public static void main(String[] args) {

        Problem10_MultiLevelCache cache = new Problem10_MultiLevelCache();

        cache.L3.put("vid1", "Movie");

        System.out.println(cache.getVideo("vid1"));
    }
}