package interviewquestions;

public class VowelConsonantCount
{
    static void calculateVowelConstantCount(String str)
    {
        int vowels = 0;
        int consonants = 0;

        char c  [] = str.toLowerCase().toCharArray();
         for( char ch : c)
         {

                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    vowels++;
                } else {
                    consonants++;
                }

        }

        System.out.println("Number of vowels: " + vowels);
        System.out.println("Number of consonants: " + consonants);
    }


    public static void main(String args[])
    {
        calculateVowelConstantCount("Hello World");
    }
}
