import java.util.Scanner;

class SumOfOddNumbers {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter N:");
        int n = sa.nextInt();

        int sum = 0;
        for (int i = 1; i <= n; i += 2) {
            sum += i;
        }

        System.out.println("Sum of odd numbers from 1 to " + n + ": " + sum);
        sa.close();
    }
}