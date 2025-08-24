import java.util.Scanner;

public class TriangleArea {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter base in cm: ");
        double baseCm = input.nextDouble();

        System.out.print("Enter height in cm: ");
        double heightCm = input.nextDouble();

        double areaSqCm = 0.5 * baseCm * heightCm;
        double areaSqIn = areaSqCm / 6.4516; // 1 in² = 6.4516 cm²

        System.out.printf("The Area of the triangle in sq in is %.4f and sq cm is %.4f\n", areaSqIn, areaSqCm);
    }
}

