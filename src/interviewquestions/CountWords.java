package interviewquestions;

import java.util.Scanner;

public class CountWords
{


    static void countWords(String str)
    {
        String[] words = str.trim().split("\\s+");
        System.out.println("Number of words: " + words.length);
    }

    public static void main(String args[])
    {
        System.out.print("Enter a sentence: ");
        Scanner sc = new Scanner(System.in);
        countWords(sc.nextLine());
    }
}
