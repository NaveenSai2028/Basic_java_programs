import java.util.Scanner;

class TemperatureConverterMenu {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("1. Celsius to Fahrenheit\n2. Fahrenheit to Celsius");
        System.out.println("Enter your choice (1 or 2):");
        int choice = sa.nextInt();

        switch (choice) {
            case 1:
                System.out.println("Enter Temperature in Celsius:");
                double c = sa.nextDouble();
                double f = (c * 9.0 / 5.0) + 32;
                System.out.println("Temperature in Fahrenheit: " + f);
                break;
            case 2:
                System.out.println("Enter Temperature in Fahrenheit:");
                double fahr = sa.nextDouble();
                double cel = (fahr - 32) * 5.0 / 9.0;
                System.out.println("Temperature in Celsius: " + cel);
                break;
            default:
                System.out.println("Invalid choice");
        }
        sa.close();
    }
}