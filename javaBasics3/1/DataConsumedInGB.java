import java.util.Scanner;

class DataConsumedInGB {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter data in MB:");
        double mb = sa.nextDouble();

        System.out.println("Enter data in KB:");
        double kb = sa.nextDouble();

        double totalGB = (mb / 1024.0) + (kb / (1024.0 * 1024.0));
        System.out.printf("Total data consumed in GB: %.6f GB\n", totalGB);
        sa.close();
    }
}