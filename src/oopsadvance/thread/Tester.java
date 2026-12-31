package oopsadvance.thread;

/**
 * Inside the java program so far there was which is known as main thread.
 * Main thread is automatically started by the jvm at the start of the program.
 * It means our main method always get executed on the main thread.
 *
 */
public class Tester
{
    public static void main(String args[])
    {
        Thread t = Thread.currentThread();
        System.out.println("Thread Name => " + t.getName());
        System.out.println("Thread Priority => " + t.getPriority());

        t.setName("MyThread");
        t.setPriority(7);

        // Suspending threads for 5 seconds

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("Thread Name => " + t.getName());
        System.out.println("Thread Priority => " + t.getPriority());

    }
}
