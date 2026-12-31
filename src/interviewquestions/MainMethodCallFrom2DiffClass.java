package interviewquestions;

/** Calling main() of class 1 from another class 2
 *
 *  yes, we can call the main() method from 1 class to another class using class.main().
 *  We should pass a string type array to main metod.
 */

class Test
{
    public static void main(String args[])
    {
        for(String s : args)
        {
            System.out.println(s);
        }
    }
}


public class MainMethodCallFrom2DiffClass
{
    public static void main(String args[])
    {
        String names[] = {"Raj","Sonal","Gopi","Komal","Khushi"};
         Test.main(names);
    }
}
