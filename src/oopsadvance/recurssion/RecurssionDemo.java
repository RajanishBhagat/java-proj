package oopsadvance.recurssion;

/**
 * Recursion in Java is a programming technique where a method calls itself to solve a problem
 * Instead of using loops like for or while to repeat a task, recursion breaks a complex problem down into smaller, manageable sub problems of the same type.
 *
 *  Advantages :
 *    Simpler and clean code.
 *    Ideal for nested and hierarchical problems.
 *    Useful in solving the DSA techniques, by overall reducing the operating time.
 *
 *  Disavanatages :
 *    Memory overhead
 *    Slower performance
 *
 *
 */
public class RecurssionDemo
{
    public static int sum(int k) {
        if (k > 0) {
            return k + sum(k - 1);
        } else {
            return k;
        }
    }

    public static void main(String[] args) {
        int result = sum(10);
        System.out.println(result);
    }
}
