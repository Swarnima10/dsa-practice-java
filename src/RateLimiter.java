import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

// Token Bucket Algorithm — simplest to explain and code
public class RateLimiter {

    private final int maxRequests;      // max per window
    private final long windowSizeMs;    // window in milliseconds
    
    // userId → list of request timestamps
    private Map<String, LinkedList<Long>> userRequests;

    public RateLimiter(int maxRequests, long windowSizeMs) {
        this.maxRequests = maxRequests;
        this.windowSizeMs = windowSizeMs;
        this.userRequests = new HashMap<>();
    }

    public synchronized boolean allowRequest(String userId) {
        long now = System.currentTimeMillis();
        long windowStart = now - windowSizeMs;

        // Get or create request history for this user
        userRequests.putIfAbsent(userId, new LinkedList<>());
        LinkedList<Long> timestamps = userRequests.get(userId);

        // Remove timestamps outside the window
        while (!timestamps.isEmpty() && timestamps.getFirst() < windowStart) {
            timestamps.removeFirst();
        }

        // Check if under limit
        if (timestamps.size() < maxRequests) {
            timestamps.addLast(now);
            return true;  // allowed
        }

        return false;  // rate limited
    }
}