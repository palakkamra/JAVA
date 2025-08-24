 import java.util.Scanner;

public class QuotientAndRemainder {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first integer: ");
        int num1 = input.nextInt();

        System.out.print("Enter second integer: ");
        int num2 = input.nextInt();

        if (num2 == 0) {
            System.out.println("Division by zero is not allowed.");
        } else {
            int quotient = num1 / num2;
            int remainder = num1 % num2;
            System.out.printf("The Quotient is %d and Remainder is %d of two numbers %d and %d\n",
                              quotient, remainder, num1, num2);
        }
    }
}
 
