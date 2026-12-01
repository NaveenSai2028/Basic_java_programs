import java.util.Scanner;

class ElectricityBillCalculator {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter Units Consumed:");
        int units = sa.nextInt();
        double bill = 0;

        if (units <= 100) {
            bill = units * 2.0;
        } else if (units <= 200) {
            bill = (100 * 2.0) + ((units - 100) * 3.0);
        } else {
            bill = (100 * 2.0) + (100 * 3.0) + ((units - 200) * 5.0);
        }

        System.out.println("Total Electricity Charge: Rs. " + bill);
        sa.close();
    }
}