import java.util.Scanner;

class ProductOfDigits {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter a Number:");
        int num = Math.abs(sa.nextInt());

        int product = (num == 0) ? 0 : 1;
        while (num > 0) {
            product *= num % 10;
            num /= 10;
        }

        System.out.println("Product of digits: " + product);
        sa.close();
    }
}