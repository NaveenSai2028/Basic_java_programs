import java.util.Scanner;

class SpyNumberCheck {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter a Number:");
        int num = Math.abs(sa.nextInt());

        int sum = 0;
        int product = 1;
        int temp = num;

        if (temp == 0) {
            product = 0;
        } else {
            while (temp > 0) {
                int digit = temp % 10;
                sum += digit;
                product *= digit;
                temp /= 10;
            }
        }

        if (sum == product) {
            System.out.println(num + " is a Spy Number");
        } else {
            System.out.println(num + " is not a Spy Number");
        }
        sa.close();
    }
}

