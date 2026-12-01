import java.util.Scanner;

class ExamAttendanceEligibility {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter Attendance Percentage:");
        double attendance = sa.nextDouble();

        if (attendance >= 75.0) {
            System.out.println("Eligible for the exam");
        } else {
            System.out.println("Not eligible for the exam");
        }
        sa.close();
    }
}