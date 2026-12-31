package oopsadvance.lamdaexpression.lambdaexample;

public class Main
{
    public static void main(String args[])
    {
       /*
                //create sepearate class and implements the interface (This is older way that we are working with interface

                MyInterface ii = new InterfaceImplement();
                     ii.sayHello();

        */


      //anonymous class for implementing interface

    /**
         * New Way with anonymous class
         If you will see below, object of  MyInterface ii = new MyInterface(), actually it is not, because we can't create an object of interface.
         actually you are creating the object of child class of the interface new MyInterface() means here new MyInterface() will work as parent.
         Where is child class, so here child class is anonymous and their class body is

         {
         public void sayHello() {
         System.out.println("Hello from anonymous class");
         }
         }

         means after new MyInterface(), one anonymous class exist,
   */
        MyInterface ii = new MyInterface() {
            @Override
            public void sayHello() {
                System.out.println("Hello from sayHello() from anonymous class");
            }
        };

        ii.sayHello();

        MyInterface ii2 = new MyInterface() {
            @Override
            public void sayHello() {
                System.out.println("Hello from sayHello() from anonymous class");
            }
        };

        ii2.sayHello();


        // Using lambda expression

        MyInterface i = () ->{
            System.out.println("This is first time using lambda");
        };

        i.sayHello();

        MyInterface i2 = () ->{
            System.out.println("This is second time using lambda");
        };

        i2.sayHello();

    }
}
