package oopsadvance.stringclass;

/**
 * StringBuilder is a mutable class in Java used to create and modify strings efficiently without creating new objects.
 * It is present in the java.lang package and is not thread-safe (not synchronized).
 *
 * It allows efficient string manipulation such as append, insert, delete, and replace operations.
 * It is faster than String because it modifies the same object instead of creating new objects.
 *
 * Why is StringBuilder Faster?
 *         String (Immutable)
 *                 String s = "Java";
 *                 s = s + " Programming";
 *        // Creates a new object.
 *
 *         StringBuilder (Mutable)
 *            StringBuilder sb = new StringBuilder("Java");
 *            sb.append(" Programming");
 *       // Modifies the same object.
 *
 */

public class StringBuilderMethodsDemo {

    public static void main(String[] args) {

        // Constructor
        StringBuilder sb = new StringBuilder("Java");

        System.out.println("Initial String : " + sb);

        // 1. append()
        sb.append(" Programming");
        System.out.println("append() : " + sb);     // append() : Java Programming

        // 2. insert()
        sb.insert(0, "Hello ");
        System.out.println("insert() : " + sb);    // insert() : Hello Java Programming

        // 3. replace()
        sb.replace(0, 5, "Hi");
        System.out.println("replace() : " + sb);     // replace() : Hi Java Programming

        // 4. delete()
        sb.delete(0, 3);
        System.out.println("delete() : " + sb);     // delete() : Java Programming

        // 5. deleteCharAt()
        sb.deleteCharAt(0);
        System.out.println("deleteCharAt() : " + sb);  // deleteCharAt() : ava Programming

        // 6. charAt()
        System.out.println("charAt(2) : " + sb.charAt(2));    // charAt(2) : a

        // 7. setCharAt()     // Modify character
        sb.setCharAt(0, 'X');
        System.out.println("setCharAt() : " + sb);           // setCharAt() : Xva Programming

        // 8. length()
        System.out.println("length() : " + sb.length());      // length() : 15

        // 9. capacity()  // Get internal buffer size
        System.out.println("capacity() : " + sb.capacity());  // capacity() : 42

        // 10. ensureCapacity()   //
        sb.ensureCapacity(100);
        System.out.println("ensureCapacity() : " + sb.capacity());    // ensureCapacity() : 100

        // 11. substring()       // Extract portion of string
        System.out.println("substring(2) : "
                + sb.substring(2));              // substring(2) : a Programming

        System.out.println("substring(2,6) : "
                + sb.substring(2, 6));                // substring(2,6) : a Pr

        // 12. indexOf()   // Search text
        System.out.println("indexOf(\"Programming\") : "
                + sb.indexOf("Programming"));            // indexOf("Programming") : 4

        // 13. lastIndexOf()
        sb.append(" Programming");
        System.out.println("lastIndexOf(\"Programming\") : "
                + sb.lastIndexOf("Programming"));      // lastIndexOf("Programming") : 16

        // 14. reverse()    // Reverse string
        sb.reverse();
        System.out.println("reverse() : " + sb);       // reverse() : gnimmargorP gnimmargorP avX

        // Reverse back
        sb.reverse();

        // 15. toString()
        String str = sb.toString();
        System.out.println("toString() : " + str);         // toString() : Xva Programming Programming

        // 16. append different data types
        sb.append(" Age=").append(30)
                .append(" Salary=").append(50000.50)
                .append(" Active=").append(true);

        System.out.println("append(datatypes) : " + sb);      // append(datatypes) : Xva Programming Programming Age=30 Salary=50000.5 Active=true
    }
}