import java.util.Scanner;

class PricePercentageIncrease {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter old price:");
        double oldPrice = sa.nextDouble();

        System.out.println("Enter new price:");
        double newPrice = sa.nextDouble();

        double percentageIncrease = ((newPrice - oldPrice) / oldPrice) * 100.0;
        System.out.printf("Percentage increase: %.2f%%\n", percentageIncrease);
        sa.close();
    }
}