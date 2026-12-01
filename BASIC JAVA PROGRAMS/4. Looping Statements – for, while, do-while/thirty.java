import java.util.Scanner;

class thirty {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter N:");
        int n = sa.nextInt();

        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }

        System.out.println("Sum from 1 to " + n + " is: " + sum);
        sa.close();
    }
}