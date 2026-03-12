import java.util.*;

public class Problem5_WebsiteAnalytics {

    HashMap<String, Integer> pageViews = new HashMap<>();
    HashMap<String, Set<String>> uniqueVisitors = new HashMap<>();

    public void processEvent(String url, String user) {

        pageViews.put(url, pageViews.getOrDefault(url, 0) + 1);

        uniqueVisitors.putIfAbsent(url, new HashSet<>());
        uniqueVisitors.get(url).add(user);
    }

    public static void main(String[] args) {

        Problem5_WebsiteAnalytics analytics = new Problem5_WebsiteAnalytics();

        analytics.processEvent("/news", "user1");
        analytics.processEvent("/news", "user2");

        System.out.println(analytics.pageViews);
    }
}