import java.util.Scanner;

class twenty_five {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter Product Category (Electronics / Groceries / Clothing):");
        String category = sa.nextLine().toLowerCase();

        System.out.println("Enter Product Amount:");
        double amount = sa.nextDouble();
        double discountRate = 0.0;

        switch (category) {
            case "electronics":
                discountRate = 0.10;
                break;
            case "groceries":
                discountRate = 0.05;
                break;
            case "clothing":
                discountRate = 0.15;
                break;
            default:
                discountRate = 0.0;
        }

        double discount = amount * discountRate;
        double finalBill = amount - discount;

        System.out.println("Discount Applied: " + discount);
        System.out.println("Final Bill Amount: " + finalBill);
        sa.close();
    }
}