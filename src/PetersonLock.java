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
        long id = Thread.currentThread().threadId();//not sure if this is right
        return (int) (id % 2);  //Map to 0 or 1
    }
}