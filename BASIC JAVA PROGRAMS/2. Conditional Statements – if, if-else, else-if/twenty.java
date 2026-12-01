import java.util.Scanner;

class twenty {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter a Number:");
        int num = sa.nextInt();

        if (num % 5 == 0 && num % 11 == 0) {
            System.out.println(num + " is divisible by both 5 and 11");
        } else {
            System.out.println(num + " is not divisible by both 5 and 11");
        }
        sa.close();
    }
}