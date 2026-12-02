import java.util.Scanner;

class SumOfSquaresSeries {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter number of terms (N):");
        int n = sa.nextInt();

        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i * i;
        }

        System.out.println("Sum of the series: " + sum);
        sa.close();
    }
}