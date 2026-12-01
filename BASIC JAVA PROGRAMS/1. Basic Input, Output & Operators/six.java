import java.util.Scanner;

class six {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter Temperature in Celsius:");
        double celsius = sa.nextDouble();

        double fahrenheit = (celsius * 9.0 / 5.0) + 32;

        System.out.println("Temperature in Fahrenheit: " + fahrenheit);
        sa.close();
    }
}