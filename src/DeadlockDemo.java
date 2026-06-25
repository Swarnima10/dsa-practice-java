import java.util.concurrent.locks.ReentrantLock;

public class DeadlockDemo {
    static final Object LOCK_A = new Object();
    static final Object LOCK_B = new Object();
 
    // ── DEADLOCK: Thread1 holds A, waits for B ─────────────
    //             Thread2 holds B, waits for A
    
    static void createDeadlock() {
    	Thread t1 = new Thread(()-> {
    		synchronized(LOCK_A) {
    			System.out.println("T1:Acquired LOCK A");
    			try {Thread.sleep(100);} catch(InterruptedException e) {}
    			System.out.println("T1:Waiting for LOCK B");
    			synchronized (LOCK_B) {
    				System.out.println("T1: Acquired LOCK B");
					
				}
    		}
    		
    	});
    	Thread t2 = new Thread(()-> {
    		synchronized(LOCK_B) {
    			System.out.println("T2:Acquired LOCK B");
    			try {Thread.sleep(100);} catch(InterruptedException e) {}
    			System.out.println("T2:Waiting for LOCK A");
    			synchronized (LOCK_A) {
    				System.out.println("T2: Acquired LOCK A");
					
				}
    		}
    		
    	});
    	t1.start();t2.start();
    	
    }
 
    // ── PREVENTION: Always acquire locks in the same order ─
    
    
   
    static void preventDeadlock() {
        Thread t1 = new Thread(() -> {
            synchronized (LOCK_A) {         // Always A first
                synchronized (LOCK_B) {     // Then B
                    System.out.println("T1: done safely");
                }
            }
        });
 
        Thread t2 = new Thread(() -> {
            synchronized (LOCK_A) {         // Same order: A first
                synchronized (LOCK_B) {     // Then B
                    System.out.println("T2: done safely");
                }
            }
        });
 
        t1.start(); t2.start();
    }
 
    // ── PREVENTION 2: tryLock with timeout (ReentrantLock) ─
    static void preventWithTryLock() throws InterruptedException {
        java.util.concurrent.locks.ReentrantLock lockA =
            new java.util.concurrent.locks.ReentrantLock();
        java.util.concurrent.locks.ReentrantLock lockB =
            new java.util.concurrent.locks.ReentrantLock();
 
        Thread t1 = new Thread(() -> {
            try {
                if (lockA.tryLock(1, java.util.concurrent.TimeUnit.SECONDS)) {
                    try {
                        if (lockB.tryLock(1, java.util.concurrent.TimeUnit.SECONDS)) {
                            try { System.out.println("T1: both locks acquired"); }
                            finally { lockB.unlock(); }
                        } else {
                            System.out.println("T1: could not get LOCK_B, backing off");
                        }
                    } finally { lockA.unlock(); }
                }
            } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        });
        t1.start();
    }
    
   
    public static void main(String[] args) throws InterruptedException {
        preventDeadlock();   // safe version
        preventWithTryLock(); // tryLock version
    }
}


