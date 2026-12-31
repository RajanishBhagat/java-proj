package interviewquestions;

import java.util.HashMap;

/**
 * Declare a Hashmap in Java of {char, int}.
 * Traverse in the string, check if the Hashmap already contains the traversed character or not.
 * If it is present, then increase its count using get() and put() function in Hashmap.
 * Once the traversal is completed, traverse in the Hashmap and print the character and its frequency.
 * Below is the implementation of the above approach.
 */
public class OccurenceOfCharInString
{
    static void characterCount(String str)
    {
        HashMap<Character, Integer> map = new HashMap();

        char[] strArray = str.toCharArray();

        for (char c : strArray)
        {
            if (map.containsKey(c))
            {
                map.put(c,map.get(c)+1);    // If char is present in map then increment count by 1
            }
            else
            {
                map.put(c, 1);             // If char is not present in map then set value as  1
            }

        }

        System.out.println(map);
    }

    public static void main(String args[])
    {
           String str = "Ajitj";
           characterCount(str);
    }
}
