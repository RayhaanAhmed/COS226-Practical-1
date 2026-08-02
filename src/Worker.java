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
                    Thread.sleep(100);
                } catch (InterruptedException e) {}
            lock.unlock();
            try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {}
            System.out.println("Unlock success");
            
        }
        
    }
    public int getSuccessCount(){
        return successCount;
    }
}

//This gives a thread an id so we can identify them