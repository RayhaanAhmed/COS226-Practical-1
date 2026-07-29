public class PetersonLock implements Lock {
    private int victim;
    private boolean [] flag = new boolean[2];
    @Override

    public void lock (){
        int i = getThreadId();
        int j = i-1;

        flag[i] = true;
        victim = i;

        while(flag[j] && victim == i){

        }
    }
    @Override
    public void unlock(){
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