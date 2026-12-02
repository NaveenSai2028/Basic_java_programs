import java.util.Scanner;

class StudentResultMenu {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter marks for 3 subjects:");
        double m1 = sa.nextDouble();
        double m2 = sa.nextDouble();
        double m3 = sa.nextDouble();

        double total = m1 + m2 + m3;
        double average = total / 3.0;

        System.out.println("1. Total Marks\n2. Average Marks\n3. Grade");
        System.out.println("Select an option:");
        int choice = sa.nextInt();

        switch (choice) {
            case 1:
                System.out.printf("Total Marks: %.2f\n", total);
                break;
            case 2:
                System.out.printf("Average Marks: %.2f\n", average);
                break;
            case 3:
                if (average >= 90) {
                    System.out.println("Grade: A+");
                } else if (average >= 80) {
                    System.out.println("Grade: A");
                } else if (average >= 70) {
                    System.out.println("Grade: B");
                } else if (average >= 60) {
                    System.out.println("Grade: C");
                } else if (average >= 50) {
                    System.out.println("Grade: D");
                } else {
                    System.out.println("Grade: F");
                }
                break;
            default:
                System.out.println("Invalid option");
        }
        sa.close();
    }
}