 import java.util.Scanner;

public class DoubleOperations {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter double a: ");
        double a = input.nextDouble();

        System.out.print("Enter double b: ");
        double b = input.nextDouble();

        System.out.print("Enter double c: ");
        double c = input.nextDouble();

        double expr1 = a + b * c;   
        double expr2 = a * b + c;   
        double expr3 = c + a / b;   
        double expr4 = a % b + c;   

        System.out.printf("The results of Double Operations are %.6f, %.6f, %.6f, and %.6f\n",
                          expr1, expr2, expr3, expr4);
    }
}
 
