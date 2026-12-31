/**
 * When we need to compare a value of a variable against the list of values, We need to use Switch.
 * The switch case is a decision-making statement used to execute different blocks of code based on the value of a variable or expression.
 * Syntax of Switch Case :
             switch (expression) {

             case value1:
             // Code to execute
             break;

             case value2:
             // Code to execute
             break;

             case value3:
             // Code to execute
             break;

             default:
             // Executes when no case matches
             }
 *  Explanation of keywords
             Keyword	        Meaning
             switch	        Starts the switch statement.
             case	        Defines a possible matching value.
             break	        Terminates the switch statement.
             default	    Executes when no case matches.

 * What is the purpose of break?
     The break keyword terminates the switch statement after executing the matching case.
      Example without break:
             public class SwitchDemo {

             public static void main(String[] args) {

             int day = 2;

             switch (day) {

             case 1:
             System.out.println("Monday");

             case 2:
             System.out.println("Tuesday");

             case 3:
             System.out.println("Wednesday");

             case 4:
             System.out.println("Thursday");

             default:
             System.out.println("Invalid Day");
             }
             }
             }

 Output:     Tuesday
             Wednesday
             Thursday
             Invalid Day
    // Because we did not use break. Java continues executing statements in subsequent cases. This behaviour is called fall-through.

 * What is the purpose of default?  => If any case value will not match bydefault, statement under default section will execute.
 *  Switch Case with String => Java also supports String values in switch statements.
                 public class SwitchStringDemo {

                 public static void main(String[] args) {

                 String browser = "Chrome";

                 switch (browser) {

                 case "Chrome":
                 System.out.println("Launching Chrome Browser");
                 break;

                 case "Firefox":
                 System.out.println("Launching Firefox Browser");
                 break;

                 case "Edge":
                 System.out.println("Launching Edge Browser");
                 break;

                 default:
                 System.out.println("Unsupported Browser");
                 }
                 }
                 }

    Output : Launching Chrome Browser
 *
 * Switch Case with Arrow Operator (Java 14+)
        Java 14 introduced the modern switch syntax using ->.
                 public class SwitchDemo {

                 public static void main(String[] args) {

                 int day = 3;

                 switch (day) {

                 case 1 -> System.out.println("Monday");

                 case 2 -> System.out.println("Tuesday");

                 case 3 -> System.out.println("Wednesday");

                 case 4 -> System.out.println("Thursday");

                 default -> System.out.println("Invalid Day");
                 }
                 }
                 }
 *  Important differences:
       - Traditional switch uses : and generally requires break.
       - Modern arrow switch uses -> and does not require break.
       - Arrow cases do not fall through into subsequent cases.
 * Is the default block mandatory? =>  No, the default block is optional in Java switch statements.
 * Can we use duplicate case values? => No, Java does not allow duplicate case labels within the same switch statement.
         If we use duplicate case values, the compiler generates a compilation error.
 *
 *
 *
 */

public class SwitchDemo {

    public static void main(String[] args) {

        int day = 3;

        switch (day) {

            case 1:
                System.out.println("Monday");
                break;

            case 2:
                System.out.println("Tuesday");
                break;

            case 3:
                System.out.println("Wednesday");
                break;

            case 4:
                System.out.println("Thursday");
                break;

            case 5:
                System.out.println("Friday");
                break;

            default:
                System.out.println("Invalid Day");
        }
    }
}