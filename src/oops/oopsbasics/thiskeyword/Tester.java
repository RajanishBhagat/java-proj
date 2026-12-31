package oops.oopsbasics.thiskeyword;

/**
 *   this() function is used to call from one constructor to other constructor with in a same class.
 *   like a same super() function is used to call  child class's constructor to parent class's constructor.
 *
 *
 *   this() function must be first statement with in constructor.
 *
 *
 */
public class Tester
{
    Tester() {
        System.out.println("Default Constructor");
    }

    Tester(int id) {

        this();

        System.out.println(id);
    }

 // Pass the Current Object as a Method Argument
    void display(Tester obj) {
        System.out.println("Object Received");
    }

    void show() {

        display(this);
    }


    public static void main(String[] args) {

        Tester test = new Tester(101);
           test.show();

    }
}
