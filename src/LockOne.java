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
        long id = Thread.currentThread().threadId();//not sure if this is right
        return (int) (id % 2);  //Map to 0 or 1
    }

}