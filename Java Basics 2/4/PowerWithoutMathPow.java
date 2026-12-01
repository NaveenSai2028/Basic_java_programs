import java.util.Scanner;

class PowerWithoutMathPow {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter Base:");
        int base = sa.nextInt();

        System.out.println("Enter Exponent (non-negative):");
        int exp = sa.nextInt();

        long result = 1;
        for (int i = 1; i <= exp; i++) {
            result *= base;
        }

        System.out.println("Result: " + result);
        sa.close();
    }
}