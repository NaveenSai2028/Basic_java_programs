import java.util.Scanner;

class DigitalRoot {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num = sa.nextInt();

        while (num >= 10) {
            int sum = 0;
            while (num > 0) {
                sum += num % 10;
                num /= 10;
            }
            num = sum;
        }

        System.out.println("Digital root: " + num);
        sa.close();
    }
}