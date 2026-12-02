import java.util.Scanner;

class ValidDate {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter day, month, and year:");
        int day = sa.nextInt();
        int month = sa.nextInt();
        int year = sa.nextInt();

        boolean isValid = false;
        if (year >= 1 && month >= 1 && month <= 12 && day >= 1) {
            int maxDays = 31;
            if (month == 4 || month == 6 || month == 9 || month == 11) {
                maxDays = 30;
            } else if (month == 2) {
                boolean isLeap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
                maxDays = isLeap ? 29 : 28;
            }
            if (day <= maxDays) {
                isValid = true;
            }
        }

        System.out.println(isValid ? "Valid Date" : "Invalid Date");
        sa.close();
    }
}