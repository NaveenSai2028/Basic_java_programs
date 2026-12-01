import java.util.Scanner;

class DrivingLicenseEligibility {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter Age:");
        int age = sa.nextInt();

        if (age >= 18) {
            System.out.println("Eligible for a driving license");
        } else {
            System.out.println("Not eligible for a driving license");
        }
        sa.close();
    }
}