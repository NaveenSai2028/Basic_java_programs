import java.util.Scanner;
class cal_total_working_hours {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter login time (in 24-hour format): ");
        int loginTime = scanner.nextInt();
        System.out.println("Enter logout time (in 24-hour format): ");
        int logoutTime = scanner.nextInt();
        int minutesWorked = (logoutTime - loginTime) * 60;
        int hoursWorked = minutesWorked / 60;
        System.out.println("Total working hours and minutes: " + hoursWorked + " hours and " + minutesWorked + " minutes3 ");
        


        
    }
}