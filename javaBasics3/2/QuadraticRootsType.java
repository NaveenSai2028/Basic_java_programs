
import java.util.Scanner;

class QuadraticRootsType {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter coefficients a, b, and c:");
        double a = sa.nextDouble();
        double b = sa.nextDouble();
        double c = sa.nextDouble();

        if (a == 0) {
            System.out.println("Not a quadratic equation");
        } else {
            double d = (b * b) - (4 * a * c);
            if (d > 0) {
                System.out.println("Real and distinct roots");
            } else if (d == 0) {
                System.out.println("Real and equal roots");
            } else {
                System.out.println("Complex / Imaginary roots");
            }
        }
        sa.close();
    }
}