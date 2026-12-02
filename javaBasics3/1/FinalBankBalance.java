import java.util.Scanner;

class FinalBankBalance {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter principal amount:");
        double principal = sa.nextDouble();

        System.out.println("Enter annual interest rate (%):");
        double rate = sa.nextDouble();

        System.out.println("Enter number of years:");
        double years = sa.nextDouble();

        double simpleInterest = (principal * rate * years) / 100.0;
        double finalBalance = principal + simpleInterest;

        System.out.printf("Final bank balance: %.2f\n", finalBalance);
        sa.close();
    }
}