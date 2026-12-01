import java.util.Scanner;

class nine {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter Principal Amount:");
        double p = sa.nextDouble();

        System.out.println("Enter Rate of Interest:");
        double r = sa.nextDouble();

        System.out.println("Enter Time (in years):");
        double t = sa.nextDouble();

        double si = (p * r * t) / 100;

        System.out.println("Simple Interest: " + si);
        sa.close();
    }
}