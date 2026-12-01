import java.util.Scanner;

class SumOfProperFactors {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter a Number:");
        int num = sa.nextInt();

        int sum = 0;
        for (int i = 1; i <= num / 2; i++) {
            if (num % i == 0) {
                sum += i;
            }
        }

        System.out.println("Sum of factors excluding " + num + ": " + sum);
        sa.close();
    }
}