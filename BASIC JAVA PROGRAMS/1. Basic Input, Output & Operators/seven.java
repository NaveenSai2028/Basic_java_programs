import java.util.Scanner;

class seven {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter First Number:");
        int a = sa.nextInt();

        System.out.println("Enter Second Number:");
        int b = sa.nextInt();

        int temp = a;
        a = b;
        b = temp;

        System.out.println("After Swapping: a = " + a + ", b = " + b);
        sa.close();
    }
}