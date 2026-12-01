import java.util.Scanner;

class TriangleTypeCheck {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter Three Sides of a Triangle:");
        double a = sa.nextDouble();
        double b = sa.nextDouble();
        double c = sa.nextDouble();

        if (a + b > c && a + c > b && b + c > a) {
            if (a == b && b == c) {
                System.out.println("Equilateral Triangle");
            } else if (a == b || b == c || a == c) {
                System.out.println("Isosceles Triangle");
            } else {
                System.out.println("Scalene Triangle");
            }
        } else {
            System.out.println("Not a valid triangle");
        }
        sa.close();
    }
}