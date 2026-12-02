import java.util.Scanner;

class FoodOrderingMenu {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Menu:\n1. Burger - ₹120\n2. Pizza - ₹250\n3. Biryani - ₹220\n4. Coffee - ₹60");
        System.out.println("Select food item (1-4):");
        int item = sa.nextInt();

        System.out.println("Enter quantity:");
        int qty = sa.nextInt();

        double price = 0;
        String itemName = "";

        switch (item) {
            case 1:
                itemName = "Burger";
                price = 120.0;
                break;
            case 2:
                itemName = "Pizza";
                price = 250.0;
                break;
            case 3:
                itemName = "Biryani";
                price = 220.0;
                break;
            case 4:
                itemName = "Coffee";
                price = 60.0;
                break;
            default:
                System.out.println("Invalid item selected");
                sa.close();
                return;
        }

        double totalBill = price * qty;
        System.out.printf("Item: %s | Quantity: %d | Total Bill: ₹%.2f\n", itemName, qty, totalBill);
        sa.close();
    }
}