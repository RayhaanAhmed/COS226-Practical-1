public class LockOne implements Lock {
    private boolean [] flag = new boolean[2];
    @Override
    public void lock () {
        int i = getThreadId();
        int j = i-1; //other thread 
        flag[i] = true;
        while (flag[j]){
            //wait
        }
    }
    @Override
    public void unlock() {
        int i = getThreadId();
        flag[i] = false;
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