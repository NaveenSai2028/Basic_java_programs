import java.util.Scanner;

class thirteen {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter First Number:");
        int a = sa.nextInt();

        System.out.println("Enter Second Number:");
        int b = sa.nextInt();

        if (a > b) {
            System.out.println("Largest: " + a);
        } else if (b > a) {
            System.out.println("Largest: " + b);
        } else {
            System.out.println("Both numbers are equal");
        }
        sa.close();
    }
}