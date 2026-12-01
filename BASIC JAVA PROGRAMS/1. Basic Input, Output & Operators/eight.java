import java.util.Scanner;

class eight {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter First Number:");
        int a = sa.nextInt();

        System.out.println("Enter Second Number:");
        int b = sa.nextInt();

        a = a + b;
        b = a - b;
        a = a - b;

        System.out.println("After Swapping: a = " + a + ", b = " + b);
        sa.close();
    }
}