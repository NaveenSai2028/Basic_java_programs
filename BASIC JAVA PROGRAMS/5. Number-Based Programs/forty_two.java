import java.util.Scanner;

class forty_two {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter First Number:");
        int a = sa.nextInt();

        System.out.println("Enter Second Number:");
        int b = sa.nextInt();

        int x = Math.abs(a);
        int y = Math.abs(b);

        while (y != 0) {
            int temp = y;
            y = x % y;
            x = temp;
        }

        int lcm = (a == 0 || b == 0) ? 0 : Math.abs(a * b) / x;
        System.out.println("LCM: " + lcm);
        sa.close();
    }
}