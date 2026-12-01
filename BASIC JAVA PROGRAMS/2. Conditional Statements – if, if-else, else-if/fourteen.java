import java.util.Scanner;

class fourteen {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter Three Numbers:");
        int a = sa.nextInt();
        int b = sa.nextInt();
        int c = sa.nextInt();

        if (a >= b && a >= c) {
            System.out.println("Largest: " + a);
        } else if (b >= a && b >= c) {
            System.out.println("Largest: " + b);
        } else {
            System.out.println("Largest: " + c);
        }
        sa.close();
    }
}