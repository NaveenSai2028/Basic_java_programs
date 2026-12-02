import java.util.Scanner;

class ThreeFactorsNumbers {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter N:");
        int n = sa.nextInt();

        System.out.println("Numbers with exactly three factors:");
        for (int i = 1; i <= n; i++) {
            int count = 0;
            for (int j = 1; j <= i; j++) {
                if (i % j == 0) {
                    count++;
                }
            }
            if (count == 3) {
                System.out.print(i + " ");
            }
        }
        sa.close();
    }
}