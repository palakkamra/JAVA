 import java.util.Scanner;

public class BasicCalculators {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double number1 = input.nextDouble();

        System.out.print("Enter second number: ");
        double number2 = input.nextDouble();

        double addition = number1 + number2;
        double subtraction = number1 - number2;
        double multiplication = number1 * number2;
        String divisionResult;

        if (number2 != 0) {
            divisionResult = String.format("%.4f", number1 / number2);
        } else {
            divisionResult = "undefined (division by zero)";
        }

        System.out.printf(
            "The addition, subtraction, multiplication, and division value of 2 numbers %.4f and %.4f is %.4f, %.4f, %.4f, and %s\n",
            number1, number2, addition, subtraction, multiplication, divisionResult
        );
    }
}
 
