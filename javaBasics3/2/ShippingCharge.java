import java.util.Scanner;

class ShippingCharge {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter parcel weight (in kg):");
        double weight = sa.nextDouble();

        if (weight <= 0) {
            System.out.println("Invalid weight");
        } else if (weight <= 1) {
            System.out.println("Shipping charge: ₹50");
        } else if (weight <= 5) {
            System.out.println("Shipping charge: ₹100");
        } else if (weight <= 10) {
            System.out.println("Shipping charge: ₹200");
        } else {
            System.out.println("Shipping charge: ₹300");
        }
        sa.close();
    }
}