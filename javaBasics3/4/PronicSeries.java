import java.util.Scanner;

class PronicSeries {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter number of terms (N):");
        int n = sa.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.print((i * (i + 1)) + " ");
        }
        sa.close();
    }
}