package oopsadvance.stringclass;

import java.util.Arrays;
import java.util.List;

public class CompleteStringDemo {

    public static void main(String[] args) {

        System.out.println("===== STRING METHODS =====");

        String str = "  Java Programming Language  ";
        String str2 = "JAVA";

        // length() : Returns number of characters
        System.out.println("Length : " + str.length());  //  Length : 29

        // trim() : Removes leading/trailing spaces
        System.out.println("Trim : " + str.trim());     // Trim : Java Programming Language

        // strip() - Removes Unicode whitespaces (Java 11
        System.out.println("Strip : " + str.strip());    // Strip : Java Programming Language

        // charAt() - Returns character at specified index
        System.out.println("charAt(2) : " + str.charAt(2));  //charAt(2) : J

        // substring() // Returns substring from index
        System.out.println("substring(5) : " + str.substring(5));   // substring(5) : a Programming Language

        // substring(int begin, int end) // Returns substring between indexes
        System.out.println("substring(2,7) : " + str.substring(2, 7));        // substring(2,7) : Java

        // toUpperCase().  // Converts to uppercase
        System.out.println("Upper : " + str.toUpperCase());        // Upper :   JAVA PROGRAMMING LANGUAGE

        // toLowerCase().   // Converts to lowercase
        System.out.println("Lower : " + str.toLowerCase());       // Lower :   java programming language

        // equals().      // Compares content
        System.out.println("equals : " + str2.equals("JAVA"));     // equals : true

       // == compares references (memory locations) for objects, while .equals() compares the actual content of objects.

        // equalsIgnoreCase()    // Compares ignoring case
        System.out.println( "equalsIgnoreCase : "  + str2.equalsIgnoreCase("java"));    // equalsIgnoreCase : true

        // compareTo()    // Lexicographical comparison
        System.out.println(  "compareTo : "  + "ABC".compareTo("ABD"));             // compareTo : -1

        // contains()    // Checks if substring exists
        System.out.println( "contains : "  + str.contains("Programming"));        // contains : true

        // startsWith()     // Checks starting characters
        System.out.println("startsWith : "+ str.trim().startsWith("Java"));       // startsWith : true

        // endsWith()       // Checks ending characters
        System.out.println( "endsWith : " + str.trim().endsWith("Language"));      // endsWith : true

        // indexOf()    // First occurrence index
        System.out.println("indexOf : "   + str.indexOf('a'));                    // indexOf : 3

        // lastIndexOf()    // Last occurrence index
        System.out.println( "lastIndexOf : " + str.lastIndexOf('a'));            //  lastIndexOf : 24

        // replace()     // Replaces characters
        System.out.println( "replace : "  + str.replace('a', 'X'));   // replace :   JXvX ProgrXmming LXnguXge

        // replaceAll()   // Regex-based replacement
        System.out.println("replaceAll : " + "abc123xyz".replaceAll("[0-9]", ""));   // replaceAll : abcxyz

        // replaceFirst()    // Replaces first match
        System.out.println("replaceFirst : " + "Java Java" .replaceFirst("Java", "Python"));       // replaceFirst : Python Java

        // concat()      // Concatenates strings
        System.out.println(  "concat : " + "Hello".concat(" World"));                 // concat : Hello World

        // split()
        String data = "A,B,C,D";
        String[] arr = data.split(",");
        System.out.println( "split : "  + Arrays.toString(arr));                      // split : [A, B, C, D]

        // join()
        System.out.println(  "join : " + String.join("-", "A", "B", "C")); // join : A-B-C
        System.out.println(  "join : " + String.join(",", "A", "B", "C")); // join : A,B,C

        List<String> list =  Arrays.asList("Apple", "Banana", "Orange");
        String result = String.join(" | ", list);  // Apple | Banana | Orange

        // isEmpty()     // Checks length is 0
        System.out.println("isEmpty : "  + "".isEmpty());                // isEmpty : true

        // isBlank()      // Checks empty or spaces (Java 11)
        System.out.println( "isBlank : "  + "   ".isBlank());           // isBlank : true

        // repeat()      Repeats string (Java 11)
        System.out.println( "repeat : " + "Hi".repeat(3));        // repeat : HiHiHi

        // toCharArray()         // Converts to char array
        char[] chars = "Java".toCharArray();
        System.out.println( "toCharArray : " + Arrays.toString(chars));        // toCharArray : [J, a, v, a]

        // getBytes()      // Converts to byte array
        byte[] bytes = "ABC".getBytes();
        System.out.println("getBytes : " + Arrays.toString(bytes));        // getBytes : [65, 66, 67]

        // valueOf()     // Converts datatype to String
        System.out.println( "valueOf : " + String.valueOf(100));        // valueOf : 100

        // format()           // Creates formatted string
        String formatted = String.format(  "Name=%s Age=%d","Raj",30);

        System.out.println(  "format : "  + formatted);                  // format : Name=Raj Age=30

        // matches()    // Regex matching
        System.out.println(  "matches : " + "abc123".matches("[a-z0-9]+")); // matches : true

        // intern()      // Returns SCP reference
        String s1 = new String("Java");
        String s2 = s1.intern();
        System.out.println("intern : " + (s2 == "Java"));                // intern : true



        //---------------------------------------------------

        System.out.println("\n===== STRING BUILDER =====");

        StringBuilder sb = new StringBuilder("Java");


        // append()
        sb.append(" Programming");
        System.out.println("append : " + sb);

        // insert()
        sb.insert(0, "Hello ");
        System.out.println("insert : " + sb);

        // replace()
        sb.replace(0, 5, "Hi");
        System.out.println("replace : " + sb);

        // delete()
        sb.delete(0, 3);
        System.out.println("delete : " + sb);

        // reverse()
        System.out.println(
                "reverse : "
                        + sb.reverse());

        // reverse back
        sb.reverse();

        // capacity()
        System.out.println(
                "capacity : "
                        + sb.capacity());

        // ensureCapacity()
        sb.ensureCapacity(100);
        System.out.println(
                "capacity after ensure : "
                        + sb.capacity());

        // setCharAt()
        sb.setCharAt(0, 'X');
        System.out.println(
                "setCharAt : "
                        + sb);

        // length()
        System.out.println(
                "length : "
                        + sb.length());

        // deleteCharAt()
        sb.deleteCharAt(0);
        System.out.println(
                "deleteCharAt : "
                        + sb);

        //---------------------------------------------------

        System.out.println("\n===== STRING BUFFER =====");

        StringBuffer sf =
                new StringBuffer("Automation");

        sf.append(" Testing");
        System.out.println(
                "append : "
                        + sf);

        sf.insert(0, "Java ");
        System.out.println(
                "insert : "
                        + sf);

        sf.reverse();
        System.out.println(
                "reverse : "
                        + sf);

        sf.reverse();

        sf.replace(0, 4, "Selenium");
        System.out.println(
                "replace : "
                        + sf);

        sf.delete(0, 8);
        System.out.println(
                "delete : "
                        + sf);

        System.out.println(
                "capacity : "
                        + sf.capacity());

        System.out.println(
                "length : "
                        + sf.length());
    }
}