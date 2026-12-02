import java.util.Scanner;

class RemainingBalance {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter available money:");
        double balance = sa.nextDouble();

        System.out.println("Enter number of products:");
        int n = sa.nextInt();

        double totalCost = 0;
        for (int i = 1; i <= n; i++) {
            System.out.println("Enter price of product " + i + ":");
            totalCost += sa.nextDouble();
        }

        double remaining = balance - totalCost;
        if (remaining >= 0) {
            System.out.println("Remaining balance: " + remaining);
        } else {
            System.out.println("Insufficient balance! Short by: " + Math.abs(remaining));
        }
        sa.close();
    }
}