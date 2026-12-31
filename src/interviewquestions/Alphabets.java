package interviewquestions;

public class Alphabets
{
    public static void main(String args[]) {
        char ch;

        for (ch = 'a'; ch <= 'z'; ch++)
        {
            System.out.print(ch + ", ");
        }
        System.out.println();

        // Method 1: Using String object
        char[] cha = {'g', 'o', 'o', 'd', ' ', 'm', 'o', 'r', 'n', 'i', 'n', 'g'};
        String str = new String(cha);
        System.out.print(str + ", ");
        System.out.println();

        // Method 2: Using valueOf method
        String str2 = String.valueOf(cha);
        System.out.print(str2 + ", ");
        System.out.println();
    }
}
