package oopsadvance.stringclass;

public class StringDemo
{
    void splitMethodWorks()
    {
        String str="java string split method by javatpoint";
        String[] arr = str.split(" "); //splitting string based on whitespace
        String[] words = str.split("\\s");//splits the string based on whitespace


        System.out.println("split(String regex, int limit) with limit=2:");
        String s = new String("28/12/2013");
        String array2[]= s.split("/", 2);

        // Java String split with multiple delimiters (special characters)
        String st = " ,ab;gh,bc;pq#kk$bb";
        String[] stsplit = st.split("[,;#$]");
    }


    void replaceMethodWorks()
    {
        String str = "Java says hello world. Java String tutorial";
        String newStr = str.replaceFirst("Java", "JAVA");     //Replace first occurrence of substring "Java" with "JAVA"

        String regexResult = str.replaceFirst("[a]", "A");    ////Replace first occurrence of substring "a" with "A"
        System.out.println(newStr);
        System.out.println(regexResult);

        String s = "how to do in java provides java tutorials";
        String newS = s.replaceAll("java", "scala");
        System.out.println(newS);
    }

    void startsWithMethodDemo()
    {
        // boolean startsWith(String str) – returns true if the str is a prefix of the String.
        // boolean startsWith(String str, int fromIndex) – returns true if the String begins with str starting from the specified index fromIndex.

        String blogName = "howtodoinjava.com";
        System.out.println( blogName.startsWith("how") );               //true
        System.out.println( "howtodoinjava.com".startsWith("howto") );  //true
        System.out.println( "howtodoinjava.com".startsWith("hello") );  //false
        System.out.println( blogName.startsWith("howto", 0) );           //true
        System.out.println( "howtodoinjava.com".startsWith("howto", 2) ); //false

       // Java String endsWith() method example
       // Java String endsWith() method is used to check the suffix of the string. It verifies if given string ends with argument string or not.

        String bName = "howtodoinjava.com";
        System.out.println( bName.endsWith("com") );  //true
        System.out.println( bName.endsWith("net") );  //false

    }

    void hashCodeMethod()
    {
        String blogName = "howtodoinjava.com";
        System.out.println( blogName.hashCode() );         // 1894145264
        System.out.println( "hello world".hashCode() );    // 1794106052
    }

    public static void main(String args[])
    {
        StringDemo s = new StringDemo();
           s.replaceMethodWorks();

    }
}
