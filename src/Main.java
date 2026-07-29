public class Main {
    
    public static void main(String[] args) throws InterruptedException {
        System.out.println("COS226 Practical 1:\n");
        
        // Test 1: LockOne (Expected: DEADLOCK)
        testLock("LockOne", new LockOne());
        
        // Test 2: LockTwo (Expected: STARVATION)
        testLock("LockTwo", new LockTwo());
        
        // Test 3: Peterson (Expected: SUCCESS)
        testLock("Peterson", new PetersonLock());
        
        System.out.println("\nAll tests complete");
    }
    
    private static void testLock(String name, Lock lock) throws InterruptedException {
        System.out.println("\nTesting " + name );
        
        // Shared counter
        Counter counter = new Counter();
        
        // Two threads
        Thread t0 = new Thread(new Worker(0, lock, counter));
        Thread t1 = new Thread(new Worker(1, lock, counter));
        
        System.out.println("Starting threads...");
        t0.start();
        t1.start();
        
        // Wait 3 seconds max (to detect deadlock)
        t0.join(3000);
        t1.join(3000);
        
        // Check results
        if (t0.isAlive() || t1.isAlive()) {
            System.out.println(name + " FAILED: Threads stuck!");
            if (t0.isAlive()) t0.interrupt();
            if (t1.isAlive()) t1.interrupt();
        } else {
            System.out.println( name + " SUCCESS!");
        }
        
    }
    
}