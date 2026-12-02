import java.util.Scanner;

class CircularPrime {
    static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num = sa.nextInt();

        int digits = 0;
        int temp = num;
        while (temp > 0) {
            digits++;
            temp /= 10;
        }

        int multiplier = (int) Math.pow(10, digits - 1);
        int rotated = num;
        boolean isCircularPrime = true;

        for (int i = 0; i < digits; i++) {
            if (!isPrime(rotated)) {
                isCircularPrime = false;
                break;
            }
            int lastDigit = rotated % 10;
            rotated = (lastDigit * multiplier) + (rotated / 10);
        }

        System.out.println(isCircularPrime && num > 1 ? "Circular Prime" : "Not a Circular Prime");
        sa.close();
    }
}