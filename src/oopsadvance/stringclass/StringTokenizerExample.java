package oopsadvance.stringclass;

import java.util.StringTokenizer;

/**
 * StringTokenizer is a class in the java.util package used to break a string into smaller parts called tokens based on a delimiter.
 * It is similar to split(), but it is an older (legacy) class.
 *
 *
 */
public class StringTokenizerExample
{
    public static void main(String[] args) {

        String str = "Java is easy";

        StringTokenizer st = new StringTokenizer(str);

        while (st.hasMoreTokens()) {
            System.out.println(st.nextToken());
        }

        System.out.println("*********************************");

        String str2 = "Apple,Mango,Banana,Grapes";

        StringTokenizer st2 =
                new StringTokenizer(str2, ",");

        while (st2.hasMoreTokens()) {
            System.out.println(st2.nextToken());
        }
    }
}
