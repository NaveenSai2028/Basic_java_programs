import java.util.Scanner;

class DisariumNumber {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num = sa.nextInt();

        int temp = num;
        int digits = 0;
        while (temp > 0) {
            digits++;
            temp /= 10;
        }

        temp = num;
        int sum = 0;
        while (temp > 0) {
            int rem = temp % 10;
            sum += (int) Math.pow(rem, digits);
            digits--;
            temp /= 10;
        }

        System.out.println(sum == num ? "Disarium Number" : "Not a Disarium Number");
        sa.close();
    }
}
