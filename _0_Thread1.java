import java.util.*;
class MyThread extends Thread{
    public  void run(){
        // System.out.println(Thread.currentThread().getName());
        System.out.println("Thread Extended Running");
        for(int i=1;i<10;i++){
            System.out.println(i);
            try{
                Thread.sleep(1000);
            }catch(InterruptedException e){
                Thread.currentThread().interrupt();
                System.out.println("Thread was interrupted");
                break;
            }
        
        }
    }
}
class Task implements Runnable{
    public void run(){
        System.out.println("Runnable Implemente Running ");
    }
}
public class _0_Thread1 {
        public static void main(String[] args) throws InterruptedException {
        // // System.out.println(Thread.currentThread().getName());
        MyThread t1=new MyThread();
        // Thread t2=new Thread(new Task());
        t1.start();
        t1.join();

        // t2.start();
        // Thread t3=new Thread(()->{System.out.println("Running");});
        // System.out.println(t3.getState());
        // t3.start();System.out.println(t3.getState());
        // Thread.sleep(2000);
        
    }
}
