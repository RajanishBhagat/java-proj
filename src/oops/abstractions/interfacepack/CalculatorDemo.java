package oops.abstractions.interfacepack;

 interface CalculatorUtility {


    // Static method for addition
    static int add(int a, int b) {

        return a + b;
    }


    // Static method for subtraction
    static int subtract(int a, int b) {

        return a - b;
    }


    // Static method for multiplication
    static int multiply(int a, int b) {

        return a * b;
    }


    // Static method for division
    static double divide(int a, int b) {

        if (b == 0) {

            throw new ArithmeticException("Cannot divide by zero");
        }

        return (double) a / b;
    }
}


 class CalculatorDemo {


    public static void main(String[] args) {


        int num1 = 20;
        int num2 = 5;


        System.out.println("Addition: "
                + CalculatorUtility.add(num1, num2));


        System.out.println("Subtraction: "
                + CalculatorUtility.subtract(num1, num2));


        System.out.println("Multiplication: "
                + CalculatorUtility.multiply(num1, num2));


        System.out.println("Division: "
                + CalculatorUtility.divide(num1, num2));

    }
}
