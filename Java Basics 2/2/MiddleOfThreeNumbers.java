import java.util.Scanner;

class MiddleOfThreeNumbers {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter Three Different Numbers:");
        int a = sa.nextInt();
        int b = sa.nextInt();
        int c = sa.nextInt();

        if ((a > b && a < c) || (a < b && a > c)) {
            System.out.println("Middle value: " + a);
        } else if ((b > a && b < c) || (b < a && b > c)) {
            System.out.println("Middle value: " + b);
        } else {
            System.out.println("Middle value: " + c);
        }
        sa.close();
    }
}