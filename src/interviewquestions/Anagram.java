package interviewquestions;

import java.util.Arrays;

/**
 * An anagram means two strings contain the same characters with the same frequency, but possibly in a different order.
 * Example:
 * "listen" and "silent" → Anagram
 * "heart" and "earth" → Anagram
 * "hello" and "world" → Not Anagram
 */

public class Anagram
{
      static void checkAnagram(String str1, String str2)
      {
          char[] a = str1.toLowerCase().toCharArray();
          char[] b = str2.toLowerCase().toCharArray();

          Arrays.sort(a);
          Arrays.sort(b);

          if (Arrays.equals(a, b))
              System.out.println("Anagram");
          else
              System.out.println("Not Anagram");
      }

    public static void main(String[] args)
    {
        checkAnagram("listen","silent");


    }
}
