/*Create a Java program with three methods:
method1(): Throws an ArithmeticException (10 / 0).
method2(): Calls method1().
main(): Calls method2() and handles the exception.
Expected Behavior:
The exception propagates from method1() → method2() → main().
Catch and handle it in main(), printing "Handled exception in main".*/

public class ExceptionPropagation {
    public static void method1() {
        int result = 10 / 0;
        System.out.println("Result: " + result);
    }

    public static void method2() {
        method1();
    }

    public static void main(String[] args) {

        try {
            method2();
        } catch (ArithmeticException e) {
            System.out.println("Handled exception in main");
        }

        System.out.println("Program continues after exception handling");
    }
}
