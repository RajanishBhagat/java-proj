package oops.oopsbasics.thiskeyword;

public class Demo
{

    // Pass the Current Object to a Constructor
    Demo() {

        this(null);

        System.out.println("Default Constructor");
    }

    Demo(Demo obj) {
        System.out.println("Parameterized Constructor");
    }

    public static void main(String[] args) {

        new Demo();
    }
}

// Here, the current object (or another constructor parameter) can be passed to another constructor. A more common pattern is:
class Test {
    Test(Test obj) {
        System.out.println("Received object");
    }

    Test() {
        this(new Test(true));
    }

    private Test(boolean ignored) {
    }
}
