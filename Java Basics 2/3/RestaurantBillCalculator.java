import java.util.Scanner;

class RestaurantBillCalculator {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Menu:\n1. Burger - Rs. 120\n2. Pizza - Rs. 250\n3. Pasta - Rs. 180\n4. Sandwich - Rs. 90");
        System.out.println("Select item number (1-4):");
        int item = sa.nextInt();

        System.out.println("Enter Quantity:");
        int qty = sa.nextInt();

        int price = 0;
        switch (item) {
            case 1:
                price = 120;
                break;
            case 2:
                price = 250;
                break;
            case 3:
                price = 180;
                break;
            case 4:
                price = 90;
                break;
            default:
                System.out.println("Invalid item selection");
                sa.close();
                return;
        }

        int totalBill = price * qty;
        System.out.println("Total Bill: Rs. " + totalBill);
        sa.close();
    }
}