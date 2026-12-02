import java.util.Scanner;

class SmithNumber {
    static int sumOfDigits(int n) {
        int sum = 0;
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        return sum;
    }

    static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter a composite number:");
        int num = sa.nextInt();

        if (isPrime(num) || num <= 1) {
            System.out.println("Not a Smith Number");
            sa.close();
            return;
        }

        int originalDigitSum = sumOfDigits(num);
        int primeFactorDigitSum = 0;
        int temp = num;

        for (int i = 2; i <= temp; i++) {
            while (temp % i == 0) {
                primeFactorDigitSum += sumOfDigits(i);
                temp /= i;
            }
        }

        System.out.println(originalDigitSum == primeFactorDigitSum ? "Smith Number" : "Not a Smith Number");
        sa.close();
    }
}