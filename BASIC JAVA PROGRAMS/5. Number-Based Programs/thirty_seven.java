import java.util.Scanner;

class thirty_seven {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter a Number:");
        int num = sa.nextInt();

        int original = num;
        int sum = 0;
        int digits = String.valueOf(Math.abs(num)).length();

        int temp = Math.abs(num);
        while (temp > 0) {
            int rem = temp % 10;
            sum += Math.pow(rem, digits);
            temp /= 10;
        }

        if (original == sum && original >= 0) {
            System.out.println(original + " is an Armstrong Number");
        } else {
            System.out.println(original + " is not an Armstrong Number");
        }
        sa.close();
    }
}
