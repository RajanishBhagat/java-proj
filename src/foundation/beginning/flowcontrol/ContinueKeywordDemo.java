package foundation.beginning.flowcontrol;

public class ContinueKeywordDemo
{
    public static void main(String[] args) {

        // for loop
        for (int i = 1; i <= 10; ++i) {

            // if value of i is between 4 and 9
            // continue is executed
            if (i > 4 && i < 9) {
                continue;
            }
            System.out.println(i);
        }


       // labeled continue Statement
       // outer loop is labeled as first
        first:
        for (int i = 1; i < 6; ++i) {

            // inner loop
            for (int j = 1; j < 5; ++j) {
                if (i == 3 || j == 2)

                    // skips the current iteration of outer loop
                    continue first;
                System.out.println("i = " + i + "; j = " + j);
            }
        }


    }

}
