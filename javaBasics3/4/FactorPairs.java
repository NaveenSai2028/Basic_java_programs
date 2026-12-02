import java.util.Scanner;

class FactorPairs {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num = sa.nextInt();

        System.out.println("Factor pairs of " + num + ":");
        for (int i = 1; i * i <= num; i++) {
            if (num % i == 0) {
                System.out.println("(" + i + ", " + (num / i) + ")");
            }
        }
        sa.close();
    }
}