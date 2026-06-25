import java.util.concurrent.atomic.AtomicInteger;

public class TokenBucketRateLimiter {
	
	private final int capacity;
	private final int refillRatePerSecond;
	
	private final AtomicInteger tokens;
	private volatile long lastRefillTime;
	
	public TokenBucketRateLimiter(int capacity, int refillRatePerSecond) {
		this.capacity = capacity;
		this.refillRatePerSecond = refillRatePerSecond;
		this.tokens = new AtomicInteger(capacity);
		this.lastRefillTime = System.currentTimeMillis();
	}
	
	public boolean allowRequests() {
		refill();
		while(true) {
			int currentTokens = tokens.get();
			if(currentTokens==0) {
				return false;
			} if(tokens.compareAndSet(currentTokens, currentTokens-1))
				return true;
			
		}
		
	}

	private synchronized void refill() {
		long now = System.currentTimeMillis();
		long elapsed = now-lastRefillTime;
		int newTokens = (int)(elapsed/1000)*refillRatePerSecond;
		if(newTokens >0) {
			tokens.set(Math.min(capacity, tokens.get()+newTokens));
			lastRefillTime = now;
		}
		
	}
	
	

}
