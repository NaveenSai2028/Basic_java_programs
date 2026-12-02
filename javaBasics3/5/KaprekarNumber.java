import java.util.Scanner;

class KaprekarNumber {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num = sa.nextInt();

        if (num == 1) {
            System.out.println("Kaprekar Number");
            sa.close();
            return;
        }

        long sq = (long) num * num;
        int digits = 0;
        long temp = sq;
        while (temp > 0) {
            digits++;
            temp /= 10;
        }

        boolean isKaprekar = false;
        for (int i = 1; i < digits; i++) {
            long divisor = (long) Math.pow(10, i);
            long left = sq / divisor;
            long right = sq % divisor;
            if (right > 0 && (left + right == num)) {
                isKaprekar = true;
                break;
            }
        }

        System.out.println(isKaprekar ? "Kaprekar Number" : "Not a Kaprekar Number");
        sa.close();
    }
}