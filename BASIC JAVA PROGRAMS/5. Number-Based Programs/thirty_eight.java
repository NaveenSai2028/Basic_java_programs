import java.util.Scanner;

class thirty_eight {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter a Number:");
        int num = sa.nextInt();

        boolean isPrime = num > 1;
        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) {
                isPrime = false;
                break;
            }
        }

        if (isPrime) {
            System.out.println(num +
                 " is a Prime Number");
        } else {
            System.out.println(num + " is not a Prime Number");
        }
        sa.close();
    }
}