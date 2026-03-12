import java.util.*;

public class Problem7_AutocompleteSystem {

    HashMap<String, Integer> queries = new HashMap<>();

    public void addQuery(String q) {
        queries.put(q, queries.getOrDefault(q, 0) + 1);
    }

    public List<String> search(String prefix) {

        List<String> results = new ArrayList<>();

        for (String q : queries.keySet()) {
            if (q.startsWith(prefix)) {
                results.add(q);
            }
        }

        return results;
    }

    public static void main(String[] args) {

        Problem7_AutocompleteSystem ac = new Problem7_AutocompleteSystem();

        ac.addQuery("java tutorial");
        ac.addQuery("javascript");

        System.out.println(ac.search("jav"));
    }
}