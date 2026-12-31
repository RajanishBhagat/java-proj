package oopsadvance.stringclass;

public class StringWhiteSpace
{
    public static void main(String args[])
    {

        String mytext = "hello     there            jshiho                                 bjhi ";

        String mytext1 = mytext.trim().replaceAll("[ ]+", " ");

        System.out.println("Text with multiple white spaces : \n " + mytext);
        System.out.println("Text with single spaces : \n" + mytext1);
    }
}
