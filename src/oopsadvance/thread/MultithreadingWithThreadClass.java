package oopsadvance.thread;


class MyThread extends Thread
{
    // Overriding run() for starting he user thread
    public void run()
    {
        System.out.println("User oopsadvance.thread is started");
        for(int i=0; i<=10;i++)
        {
            System.out.println(i);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println("User oopsadvance.thread is terminated ");
    }
}


public class MultithreadingWithThreadClass
{
    // First main thread will start then user thread will start
     public static void main(String args[])
     {
         MyThread th = new MyThread();
            th.start();

         System.out.println("Main Thread is started");

         for(int i=100;i<=200;i++)
         {
             System.out.println(i);
             try {
                 Thread.sleep(1000);
             } catch (InterruptedException e) {
                 throw new RuntimeException(e);
             }
         }

     }

}


/**
 * Output
 *
 * Main Thread is started
 * User oopsadvance.thread is started
 * 100
 * 0
 * 101
 * 1
 * 102
 * 2
 * 103
 * 3
 * 104
 * 4
 *
 *
 */