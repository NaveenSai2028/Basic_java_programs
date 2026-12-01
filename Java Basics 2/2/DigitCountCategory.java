import java.util.Scanner;

class DigitCountCategory {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter a Number:");
        int num = Math.abs(sa.nextInt());

        if (num >= 10 && num <= 99) {
            System.out.println("Two-digit number");
        } else if (num >= 100 && num <= 999) {
            System.out.println("Three-digit number");
        } else if (num >= 1000) {
            System.out.println("More-than-three-digit number");
        } else {
            System.out.println("Single-digit number");
        }
        sa.close();
    }
}