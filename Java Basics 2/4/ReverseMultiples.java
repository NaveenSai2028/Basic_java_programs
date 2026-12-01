import java.util.Scanner;

class ReverseMultiples {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter Number:");
        int num = sa.nextInt();

        System.out.println("Enter N:");
        int n = sa.nextInt();

        for (int i = n; i >= 1; i--) {
            System.out.print((num * i) + " ");
        }
        sa.close();
    }
}