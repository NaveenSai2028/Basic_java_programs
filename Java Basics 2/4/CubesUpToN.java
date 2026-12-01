import java.util.Scanner;

class CubesUpToN {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter N:");
        int n = sa.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.print((i * i * i) + " ");
        }
        sa.close();
    }
}