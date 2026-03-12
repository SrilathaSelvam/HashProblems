import java.util.*;

class TokenBucket {
    int tokens;
    long lastRefill;
}

public class Problem6_RateLimiter {

    HashMap<String, TokenBucket> clients = new HashMap<>();

    public boolean checkLimit(String clientId) {

        clients.putIfAbsent(clientId, new TokenBucket());

        TokenBucket bucket = clients.get(clientId);

        if (bucket.tokens < 1000) {
            bucket.tokens++;
            return true;
        }

        return false;
    }

    public static void main(String[] args) {

        Problem6_RateLimiter limiter = new Problem6_RateLimiter();

        System.out.println(limiter.checkLimit("client1"));
    }
}