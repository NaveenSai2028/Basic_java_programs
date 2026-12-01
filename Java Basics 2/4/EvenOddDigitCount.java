import java.util.Scanner;

class EvenOddDigitCount {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter a Number:");
        int num = Math.abs(sa.nextInt());

        int evenCount = 0;
        int oddCount = 0;

        if (num == 0) {
            evenCount = 1;
        } else {
            while (num > 0) {
                int digit = num % 10;
                if (digit % 2 == 0) {
                    evenCount++;
                } else {
                    oddCount++;
                }
                num /= 10;
            }
        }

        System.out.println("Even digits: " + evenCount);
        System.out.println("Odd digits: " + oddCount);
        sa.close();
    }
}