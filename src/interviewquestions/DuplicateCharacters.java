package interviewquestions;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class DuplicateCharacters
{
    static void duplicateCharacter(String str)
    {
        int count = 0;
        char[] chars = str.toCharArray();
        for (int i = 0; i < chars.length; i++) {
            for (int j = i + 1; j < chars.length; j++) {
                if (chars[i] == chars[j]) {
                    System.out.println(chars[i]);
                    count++;
                }
            }
        }
        System.out.println("Number of duplicate element = " + count);
    }

    static void removeDuplicateCharacter(String str)
    {
        /**
         * Below why compare with -1?, The indexOf() method returns:
         * 0 or a positive number → the character is found (its position/index).
         * -1 → the character is not found.
         */

        Set<Character> set = new HashSet<>();

        for (char ch : str.toCharArray()) {
            set.add(ch);
        }

        for (char ch : set) {
            System.out.print(ch);
        }

    }

    public static void main(String[] args) {

        duplicateCharacter("Sakkettt");
        removeDuplicateCharacter("Sakkett");


    }
}