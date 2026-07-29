public class LockTwo implements Lock {
    private int victim;
    @Override
    public void lock () {
        int i = getThreadId();
        victim = i;
        while(victim == i){}
    }
    @Override
    public void unlock() {
    //unlock does nothing in lockTwo
    }
    private int getThreadId() {
        long id = Thread.currentThread().threadId();//not sure if this is right
        return (int) (id % 2);  //Map to 0 or 1
    }
}
