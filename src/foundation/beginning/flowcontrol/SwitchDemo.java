package foundation.beginning.flowcontrol;

/**
 * When we compare a value of a variable against the list of the values that time we use the switch case statement.
 * Important Facts :
 *  Default statement can be anywhere inside the switch case.
 *  We can not have more than 1 case with same value, it means duplicate case is not allowed.
 *  The data type of the switch variable and case statement must be same.
 *
 */
public class SwitchDemo
{
    public static void main(String[] args) {

        int number = 44;
        String size;

        // switch statement to check size
        switch (number) {

            case 29:
                size = "Small";
                break;

            case 42:
                size = "Medium";
                break;

            // match the value of week
            case 44:
                size = "Large";
                break;

            case 48:
                size = "Extra Large";
                break;

            default:
                size = "Unknown";
                break;

        }
        System.out.println("Size: " + size);
    }
}
