import java.util.Scanner;

class LargestPrimeDigit {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num = Math.abs(sa.nextInt());

        int maxPrimeDigit = -1;
        while (num > 0) {
            int digit = num % 10;
            if (digit == 2 || digit == 3 || digit == 5 || digit == 7) {
                if (digit > maxPrimeDigit) {
                    maxPrimeDigit = digit;
                }
            }
            num /= 10;
        }

        if (maxPrimeDigit != -1) {
            System.out.println("Largest prime digit: " + maxPrimeDigit);
        } else {
            System.out.println("No prime digits found");
        }
        sa.close();
    }
}