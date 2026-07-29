class Worker implements Runnable {
    private int id;
    private Lock lock;
    private Counter counter;
    int successCount = 0;

    public Worker (int id, Lock lock, Counter counter) {
        this.id = id;
        this.lock = lock;
        this.counter = counter;
    }
    public void run() {
        for (int i = 0; i<3; i++){
            System.out.println("Calling lock now");
            lock.lock();
            successCount++;
            counter.increment();
            System.out.println("Lock success");
            System.out.println("Calling unlock now, leaving critical section");
            try {
                    Thread.sleep(100);  // Simulate work
                } catch (InterruptedException e) {}
            lock.unlock();
            try {
                    Thread.sleep(100);  // Simulate work
                } catch (InterruptedException e) {}
            System.out.println("Unlock success");
            
        }
        /*call lock maybe 5 times in a loop with proper print statements 
        to guide us when testing. increment the counter and success if 
        it works. Print "trying to unlock or something" first then unlock
        Print a success statement at the end 
        need to use .sleep with try catch on Thread
        do this:try {
                    Thread.sleep(100);  // Simulate work
                } catch (InterruptedException e) {}
        
        */
    }
    public int getSuccessCount(){
        return successCount;
    }
}

//This gives a thread an id so we can identify them