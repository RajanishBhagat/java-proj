package oops.oopsbasics.thiskeyword;

/**
 * It means returning the current object from a method.
 * The biggest advantage of return this is that it enables method chaining (Fluent API).
 *
 */
class Employee
{

    private int id;
    private String name;
    private double salary;

    Employee setId(int id) {
        this.id = id;
        return this;
    }

    Employee setName(String name) {
        this.name = name;
        return this;
    }

    Employee setSalary(double salary) {
        this.salary = salary;
        return this;
    }

    void display() {
        System.out.println(id);
        System.out.println(name);
        System.out.println(salary);
    }
}


public class ReturnThisDemo
{
    public static void main(String[] args) {

        Employee emp = new Employee();
                 emp.setId(101)
                .setName("Raj")
                .setSalary(75000)
                .display();
    }
}
