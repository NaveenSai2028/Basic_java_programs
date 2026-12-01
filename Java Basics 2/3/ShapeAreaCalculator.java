import java.util.Scanner;

class ShapeAreaCalculator {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("1. Circle\n2. Rectangle\n3. Triangle");
        System.out.println("Enter your choice (1-3):");
        int choice = sa.nextInt();

        switch (choice) {
            case 1:
                System.out.println("Enter Radius:");
                double r = sa.nextDouble();
                System.out.println("Area of Circle: " + (Math.PI * r * r));
                break;
            case 2:
                System.out.println("Enter Length and Breadth:");
                double l = sa.nextDouble();
                double b = sa.nextDouble();
                System.out.println("Area of Rectangle: " + (l * b));
                break;
            case 3:
                System.out.println("Enter Base and Height:");
                double base = sa.nextDouble();
                double h = sa.nextDouble();
                System.out.println("Area of Triangle: " + (0.5 * base * h));
                break;
            default:
                System.out.println("Invalid choice");
        }
        sa.close();
    }
}