
public class Calculator_using_Interfaces {

    @FunctionalInterface
    interface Cal {
        double calculate(double a, double b);
    }

    public static void main(String[] args) {

        // Addition
        Cal add = (a, b) -> a + b;

        // Multiplication
        Cal mul = (a, b) -> a * b;

        // Subtraction
        Cal sub = (a, b) -> a - b;

        // Division
        Cal div = (a, b) -> {
            if (b == 0) {
                throw new ArithmeticException(
                    "Division by zero is not allowed!"
                );
            }
            return a / b;
        };

        System.out.println("Addition: " + add.calculate(2, 3));

        System.out.println("Multiplication: " + mul.calculate(4, 5));

        System.out.println("Subtraction: " + sub.calculate(20, 5));

        try {
            System.out.println("Division: " + div.calculate(10, 2));
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
