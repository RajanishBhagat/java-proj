package oopsadvance.thread;

class ThreadCreate implements  Runnable
{

    @Override
    public void run() {
        System.out.println("User thread is started");
        for(int i=0; i<=10;i++)
        {
            System.out.println(i);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println("User thread is terminated ");
    }
}



public class MultithreadingWithRunnableInterface
{
    public static void main(String args[])
    {
        ThreadCreate threadCreate = new ThreadCreate();
        Thread th = new Thread(threadCreate);    //Thread Runnable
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
