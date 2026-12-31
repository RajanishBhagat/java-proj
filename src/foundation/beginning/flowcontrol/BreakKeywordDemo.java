package foundation.beginning.flowcontrol;

/**
 * Break Keyword : break keyword is normally used in the switch case and in the loop,
 *                 because of that we exit from there where it is used.
 *
 *
 * Continue Keyword : Continue keyword used only in the loop because of that we skip the following statement
 *          and take the control back to the beginning of the loop.
 *          In this case, loop control goes to the interaction section.
 *
 * Labeled break and continue keyword is a kind of the alternative of the goto keyword, which is deprecated from the Java.
 */
public class BreakKeywordDemo
{
    public static void main(String[] args) {

        // for loop
        for (int i = 1; i <= 10; ++i) {

            // if the value of i is 5 the loop terminates
            if (i == 5) {
                break;
            }
            System.out.println(i);
        }


       // Labeled for loop
        // the for loop is labeled as first
        first:
        for( int i = 1; i < 5; i++) {

            // the for loop is labeled as second
            second:
            for(int j = 1; j < 3; j ++ ) {
                System.out.println("i = " + i + "; j = " +j);

                // the break statement breaks the first for loop
                if ( i == 2)
                    break first;
            }
        }
    }
}
