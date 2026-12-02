import java.util.Scanner;

class ExclusiveMultiple4Or6 {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num = sa.nextInt();

        boolean div4 = (num % 4 == 0);
        boolean div6 = (num % 6 == 0);

        if (div4 ^ div6) {
            System.out.println("Multiple of exactly one of 4 or 6");
        } else {
            System.out.println("Not a multiple of exactly one of 4 or 6");
        }
        sa.close();
    }
}