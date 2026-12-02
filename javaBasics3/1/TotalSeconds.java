import java.util.Scanner;

class TotalSeconds {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter days, hours, and minutes:");
        int days = sa.nextInt();
        int hours = sa.nextInt();
        int minutes = sa.nextInt();

        long totalSeconds = (days * 86400L) + (hours * 3600L) + (minutes * 60L);
        System.out.println("Total seconds: " + totalSeconds);
        sa.close();
    }
}