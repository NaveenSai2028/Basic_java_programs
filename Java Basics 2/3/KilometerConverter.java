import java.util.Scanner;

class KilometerConverter {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter distance in Kilometers:");
        double km = sa.nextDouble();

        System.out.println("Convert to:\n1. Meters\n2. Centimeters\n3. Miles");
        System.out.println("Enter your choice (1-3):");
        int choice = sa.nextInt();

        switch (choice) {
            case 1:
                System.out.println("Meters: " + (km * 1000));
                break;
            case 2:
                System.out.println("Centimeters: " + (km * 100000));
                break;
            case 3:
                System.out.println("Miles: " + (km * 0.621371));
                break;
            default:
                System.out.println("Invalid choice");
        }
        sa.close();
    }
}