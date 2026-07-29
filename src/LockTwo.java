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
        String name = Thread.currentThread().getName();
        if (name.endsWith("0")) {
            return 0;
        } else {
            return 1;
        }
    }
}
