public class PetersonLock implements Lock {
    private int victim;
    private boolean [] flag = new boolean[2];
    @Override
    public void lock () {

    }
    @Override
    public void unlock() {

    }
    private int getThreadId() {
        long id = Thread.currentThread().threadId();//not sure if this is right
        return (int) (id % 2);  //Map to 0 or 1
    }
}