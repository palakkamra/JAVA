 import java.util.Scanner;

public class FeetToYardsMiles {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter distance in feet: ");
        double feet = input.nextDouble();

        double yards = feet / 3.0;
        double miles = feet / 5280.0;

        System.out.printf("The distance in yards is %.4f while the distance in miles is %.6f\n", yards, miles);
    }
}
 
