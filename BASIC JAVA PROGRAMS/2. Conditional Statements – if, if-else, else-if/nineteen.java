import java.util.Scanner;

class nineteen {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter Marks (0-100):");
        int marks = sa.nextInt();

        if (marks >= 90 && marks <= 100) {
            System.out.println("Grade: A");
        } else if (marks >= 75 && marks <= 89) {
            System.out.println("Grade: B");
        } else if (marks >= 60 && marks <= 74) {
            System.out.println("Grade: C");
        } else if (marks >= 35 && marks <= 59) {
            System.out.println("Grade: D");
        } else if (marks >= 0 && marks < 35) {
            System.out.println("Fail");
        } else {
            System.out.println("Invalid marks");
        }
        sa.close();
    }
}
