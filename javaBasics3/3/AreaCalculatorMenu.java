import java.util.Scanner;

class AreaCalculatorMenu {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("1. Square\n2. Circle\n3. Rectangle\n4. Trapezium");
        System.out.println("Enter your choice:");
        int choice = sa.nextInt();

        switch (choice) {
            case 1:
                System.out.println("Enter side of square:");
                double side = sa.nextDouble();
                System.out.printf("Area of Square: %.2f\n", (side * side));
                break;
            case 2:
                System.out.println("Enter radius of circle:");
                double r = sa.nextDouble();
                System.out.printf("Area of Circle: %.2f\n", (Math.PI * r * r));
                break;
            case 3:
                System.out.println("Enter length and breadth of rectangle:");
                double l = sa.nextDouble();
                double b = sa.nextDouble();
                System.out.printf("Area of Rectangle: %.2f\n", (l * b));
                break;
            case 4:
                System.out.println("Enter parallel sides (a, b) and height (h) of trapezium:");
                double a = sa.nextDouble();
                double base = sa.nextDouble();
                double h = sa.nextDouble();
                System.out.printf("Area of Trapezium: %.2f\n", (0.5 * (a + base) * h));
                break;
            default:
                System.out.println("Invalid choice");
        }
        sa.close();
    }
}