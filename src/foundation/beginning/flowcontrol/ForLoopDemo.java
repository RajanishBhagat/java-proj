package foundation.beginning.flowcontrol;

public class ForLoopDemo
{
    public static void main(String[] args) {

        int n = 5;
        // for loop
        for (int i = 1; i <= n; ++i) {
            System.out.println("Java is fun");
        }


        // Display Sum of n Natural Numbers
        int sum = 0;
        int num = 1000;

        // for loop
        for (int i = 1; i <= num; i++) {
            // body inside for loop
            sum += i;     // sum = sum + i
        }

        System.out.println("Sum = " + sum);
    }

}
