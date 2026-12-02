
import java.util.Scanner;

class MobileRecharge {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Select plan (1: ₹199, 2: ₹299, 3: ₹499):");
        int choice = sa.nextInt();

        double planAmount = 0;
        switch (choice) {
            case 1:
                planAmount = 199.0;
                break;
            case 2:
                planAmount = 299.0;
                break;
            case 3:
                planAmount = 499.0;
                break;
            default:
                System.out.println("Invalid plan selected");
                sa.close();
                return;
        }

        double tax = planAmount * 0.18;
        double finalAmount = planAmount + tax;
        System.out.printf("Final recharge amount (including 18%% GST): ₹%.2f\n", finalAmount);
        sa.close();
    }
}