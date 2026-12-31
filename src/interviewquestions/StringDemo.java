package interviewquestions;

public class StringDemo
{
    static void wayToChangeStringToChar(String str)
    {
        // toCharArray() method

        char ch [] = str.toCharArray();
        for(char c : ch)
        {
            System.out.print(c);
        }

        // with the help of Array

        for(int i=0;i<str.length();i++)
        {
            char c = str.charAt(i);
            System.out.print(c);
        }
    }

    public static void main(String args[])
    {
        wayToChangeStringToChar("Hello");
    }
}
