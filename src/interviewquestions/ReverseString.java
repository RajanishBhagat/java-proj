package interviewquestions;

public class ReverseString
{
    static void revereString(String str)
    {
        String reverse = "";

        for (int i = str.length()-1  ; i >= 0 ; i--)
        {
            reverse = reverse + str.charAt(i);
        }
        System.out.println("Reverse of the string: " + reverse);
    }

    static void palindromString(String str)
    {
        String original = str;
        String reverse = "";

        for (int i = str.length()-1  ; i >= 0 ; i--)
        {
            reverse = reverse + str.charAt(i);
        }

        if(original.equals(reverse))
        {
            System.out.println("Palindrome");
        }
        else
        {
            System.out.println("Not Palindrome");
        }
    }

    public static void main(String args [] )
    {
        revereString("Raja");

        StringBuffer a = new StringBuffer("Java programming is fun");
        System.out.println(a.reverse());

        palindromString("aja");
    }
}
