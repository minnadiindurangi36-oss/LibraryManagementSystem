package util;

public class ExceptionTest {

    public static void main(String[] args) {

        try {

            int number = 10;
            int result = number / 0;

            System.out.println("Result: " + result);

        } catch (ArithmeticException e) {

            System.out.println("Error: Cannot divide by zero!");

        } finally {

            System.out.println("Program execution completed.");

        }
    }
}