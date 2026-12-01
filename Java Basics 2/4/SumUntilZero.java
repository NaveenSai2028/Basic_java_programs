import java.util.Scanner;

class SumUntilZero {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        int sum = 0;
        int num;

        System.out.println("Enter numbers (enter 0 to stop):");
        while (true) {
            num = sa.nextInt();
            if (num == 0) {
                break;
            }
            sum += num;
        }

        System.out.println("Total Sum: " + sum);
        sa.close();
    }
}