import java.util.Scanner;

class DivisibleBy3Or7 {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num = sa.nextInt();

        if (num % 3 == 0 && num % 7 == 0) {
            System.out.println("Divisible by both 3 and 7");
        } else if (num % 3 == 0) {
            System.out.println("Divisible by 3");
        } else if (num % 7 == 0) {
            System.out.println("Divisible by 7");
        } else {
            System.out.println("Not divisible by 3 or 7");
        }
        sa.close();
    }
}