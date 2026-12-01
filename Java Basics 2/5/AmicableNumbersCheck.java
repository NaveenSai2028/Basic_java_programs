import java.util.Scanner;

class AmicableNumbersCheck {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter First Number:");
        int a = sa.nextInt();

        System.out.println("Enter Second Number:");
        int b = sa.nextInt();

        int sumA = 0;
        for (int i = 1; i <= a / 2; i++) {
            if (a % i == 0) {
                sumA += i;
            }
        }

        int sumB = 0;
        for (int i = 1; i <= b / 2; i++) {
            if (b % i == 0) {
                sumB += i;
            }
        }

        if (a > 0 && b > 0 && a != b && sumA == b && sumB == a) {
            System.out.println(a + " and " + b + " are Amicable Numbers");
        } else {
            System.out.println(a + " and " + b + " are not Amicable Numbers");
        }
        sa.close();
    }
}
