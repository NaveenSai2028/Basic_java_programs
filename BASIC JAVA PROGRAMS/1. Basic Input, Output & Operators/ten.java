import java.util.Scanner;

class ten {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter Five Numbers:");
        double n1 = sa.nextDouble();
        double n2 = sa.nextDouble();
        double n3 = sa.nextDouble();
        double n4 = sa.nextDouble();
        double n5 = sa.nextDouble();

        double avg = (n1 + n2 + n3 + n4 + n5) / 5.0;

        System.out.println("Average of Five Numbers: " + avg);
        sa.close();
    }
}