import java.util.Scanner;

class DivisibleByThree {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter N:");
        int n = sa.nextInt();

        for (int i = 1; i <= n; i++) {
            if (i % 3 == 0) {
                System.out.print(i + " ");
            }
        }
        sa.close();
    }
}