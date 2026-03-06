import java.util.*;

class TokenBucket {

    int tokens;
    long lastRefill;

    public TokenBucket(int limit) {
        tokens = limit;
        lastRefill = System.currentTimeMillis();
    }
}

public class RateLimiter {

    HashMap<String, TokenBucket> clients = new HashMap<>();

    int limit = 1000;

    public boolean check(String clientId) {

        clients.putIfAbsent(clientId, new TokenBucket(limit));

        TokenBucket bucket = clients.get(clientId);

        if (bucket.tokens > 0) {
            bucket.tokens--;
            return true;
        }

        return false;
    }

    public static void main(String[] args) {

        RateLimiter limiter = new RateLimiter();

        System.out.println(limiter.check("client1"));
    }
}