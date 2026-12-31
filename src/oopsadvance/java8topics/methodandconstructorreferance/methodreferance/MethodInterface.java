package oopsadvance.java8topics.methodandconstructorreferance.methodreferance;

import java.util.Arrays;
import java.util.List;

/**
 *  Method Reference is the way to refer to a method without invoking/executing it.
 *  Method references (::) are primarily used with functional interfaces.
 *  A method reference is just a shorter form of a lambda expression, and lambda expressions can only be assigned to a functional interface (an interface having exactly one abstract method).
 *
 *  :: is the Method Reference Operator introduced in Java 8. It provides a shorthand notation for lambda expressions(or alternative of lambda expressions)
 *  that only invoke an existing method or constructor, making the code more concise and readable.
 *
 *  Syntax :  ClassName::methodName
 *            objectReference::methodName
 *
 * Diagram :
             Lambda Expression
             |
             v
             x -> System.out.println(x)
             |
             |
             v
             Method Reference
             |
             v
             System.out::println
 *
 * Difference between Lambda and Method Reference
             | Lambda                          | Method Reference                |
             | ------------------------------- | ------------------------------- |
             | More flexible                   | Shorter syntax                  |
             | Can contain multiple statements | Only refers to existing methods |
             | `x -> x.length()`               | `String::length`                |
 *
 *
 * You can use Method References (::) anywhere a Functional Interface is expected, especially with Java 8 Stream API, collections, sorting, and asynchronous programming.
 *
 * Method References (::) can be used wherever a Functional Interface is expected. They are commonly used with:
                 forEach()
                 map()
                 filter()
                 sort()
                 Optional
                 CompletableFuture
                 Constructor creation
                 Thread creation
                 Collection processing and Stream API
 *
 *
 */
public class MethodInterface
{
    public static void main(String args[])
    {
        List<String> names = Arrays.asList("Raj", "Amit");

        names.forEach(var -> System.out.println(var));
        names.forEach(System.out::println);



        // Instead of :
        names.stream()
                .map(s -> s.toUpperCase())
                .forEach(s -> System.out.println(s));

        // You can write
        names.stream()
                .map(String::toUpperCase)
                .forEach(System.out::println);
    }
}
