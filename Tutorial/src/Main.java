//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException {
        final DeadLockImplementation runner = new DeadLockImplementation();
        Thread t1 = new Thread(
                () -> {
                    try{
                        runner.firstThread();
                    }catch (InterruptedException e){
                        e.printStackTrace();
                    }
                }
        );
        Thread t2 = new Thread(()->{
            try {
                runner.secondThread();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();
        runner.printbalance();
    }
}