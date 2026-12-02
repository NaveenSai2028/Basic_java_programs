import java.util.Scanner;

class SumOfPrimeFactors {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num = sa.nextInt();

        int sum = 0;
        for (int i = 2; i <= num; i++) {
            if (num % i == 0) {
                sum += i;
                while (num % i == 0) {
                    num /= i;
                }
            }
        }

        System.out.println("Sum of distinct prime factors: " + sum);
        sa.close();
    }
}