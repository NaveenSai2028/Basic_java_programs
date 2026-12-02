import java.util.Scanner;

class ValidTime24Hour {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter hours, minutes, and seconds:");
        int hours = sa.nextInt();
        int minutes = sa.nextInt();
        int seconds = sa.nextInt();

        if (hours >= 0 && hours <= 23 && minutes >= 0 && minutes <= 59 && seconds >= 0 && seconds <= 59) {
            System.out.println("Valid 24-hour time");
        } else {
            System.out.println("Invalid 24-hour time");
        }
        sa.close();
    }
}