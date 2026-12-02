import java.util.Scanner;

class OvertimePayment {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter total hours worked:");
        double hours = sa.nextDouble();
        System.out.println("Enter overtime hourly rate:");
        double rate = sa.nextDouble();

        if (hours > 40) {
            double overtimeHours = hours - 40;
            double overtimePay = overtimeHours * rate;
            System.out.printf("Overtime payment: ₹%.2f\n", overtimePay);
        } else {
            System.out.println("No overtime payment (0 hours beyond 40)");
        }
        sa.close();
    }
}