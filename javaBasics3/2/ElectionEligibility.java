import java.util.Scanner;

class ElectionEligibility {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter age:");
        int age = sa.nextInt();

        if (age >= 25) {
            System.out.println("Eligible to vote and contest in an election");
        } else if (age >= 18) {
            System.out.println("Eligible to vote, but not eligible to contest in an election");
        } else {
            System.out.println("Not eligible to vote or contest in an election");
        }
        sa.close();
    }
}