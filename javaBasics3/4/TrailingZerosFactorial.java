import java.util.Scanner;

class TrailingZerosFactorial {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n = sa.nextInt();

        int zeros = 0;
        for (int i = 5; n / i >= 1; i *= 5) {
            zeros += n / i;
        }

        System.out.println("Number of trailing zeros: " + zeros);
        sa.close();
    }
}