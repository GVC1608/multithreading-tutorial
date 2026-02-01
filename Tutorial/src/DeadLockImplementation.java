import java.util.Random;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class DeadLockImplementation {
    private Account acc1 = new Account();
    private Account acc2 = new Account();


    private Lock lock1 = new ReentrantLock();
    private Lock lock2 = new ReentrantLock();

    public void accquireLock(Lock lock1, Lock lock2) throws InterruptedException{
        while(true){
            boolean lock1State;
            boolean lock2State;

            lock1State = lock1.tryLock();
            lock2State = lock2.tryLock();

            if (lock1State && lock2State) {
                return;
            } else if (lock1State) {
                lock1.unlock();
            }else if(lock2State) {
                lock2.unlock();
            }
            // if lock is not acquired
            Thread.sleep(1);

        }
    }

    public void firstThread() throws InterruptedException {
        Random random = new Random();
        accquireLock(lock1, lock2);
        for(int i=0; i < 10000; i++){
            try{
                Account.tranfer(acc1, acc2, random.nextInt(100));
            }finally {
                lock1.unlock();
                lock2.unlock();
            }
        }
    }

    public void secondThread() throws InterruptedException{
        Random random = new Random();
        accquireLock(lock1, lock2);
        for(int i=0; i < 10000; i++){
            try{
                Account.tranfer(acc1, acc2, random.nextInt(100));
            }finally {
                lock1.unlock();
                lock2.unlock();
            }
        }
    }

    public void printbalance() {

        System.out.println("Final balance in account: " + (acc1.getBalance() + acc2.getBalance()));

    }
}
