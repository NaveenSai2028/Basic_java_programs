import java.util.Scanner;

class ValidTriangleCheck {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter Three Sides of a Triangle:");
        double a = sa.nextDouble();
        double b = sa.nextDouble();
        double c = sa.nextDouble();

        if (a > 0 && b > 0 && c > 0 && (a + b > c) && (a + c > b) && (b + c > a)) {
            System.out.println("Valid Triangle");
        } else {
            System.out.println("Invalid Triangle");
        }
        sa.close();
    }
}