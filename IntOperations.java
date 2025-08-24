 import java.util.Scanner;

public class IntOperations {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter integer a: ");
        int a = input.nextInt();

        System.out.print("Enter integer b: ");
        int b = input.nextInt();

        System.out.print("Enter integer c: ");
        int c = input.nextInt();

        int expr1 = a + b * c;   
        int expr2 = a * b + c;   
        int expr3 = c + (b == 0 ? 0 : a / b); 
        int expr4 = (b == 0 ? 0 : a % b) + c; 

        System.out.printf("The results of Int Operations are %d, %d, %d, and %d\n",
                          expr1, expr2, expr3, expr4);
    }
}
 
