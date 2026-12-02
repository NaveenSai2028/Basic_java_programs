
import java.util.Scanner;

class AttendancePercentage {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter number of classes attended:");
        int attended = sa.nextInt();

        System.out.println("Enter total number of classes conducted:");
        int conducted = sa.nextInt();

        double percentage = ((double) attended / conducted) * 100.0;
        System.out.printf("Attendance percentage: %.2f%%\n", percentage);
        sa.close();
    }
}
