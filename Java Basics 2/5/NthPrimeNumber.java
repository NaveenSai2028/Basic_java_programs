import java.util.Scanner;

class NthPrimeNumber {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter N:");
        int n = sa.nextInt();

        int count = 0;
        int num = 1;

        while (count < n) {
            num++;
            boolean isPrime = true;
            for (int i = 2; i * i <= num; i++) {
                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) {
                count++;
            }
        }

        System.out.println("Prime number at position " + n + " is: " + num);
        sa.close();
    }
}