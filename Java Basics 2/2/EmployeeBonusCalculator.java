import java.util.Scanner;

class EmployeeBonusCalculator {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter Basic Salary:");
        double salary = sa.nextDouble();

        System.out.println("Enter Years of Experience:");
        int years = sa.nextInt();

        double bonusRate = 0.0;
        if (years >= 10) {
            bonusRate = 0.20;
        } else if (years >= 5) {
            bonusRate = 0.15;
        } else if (years >= 2) {
            bonusRate = 0.10;
        } else {
            bonusRate = 0.05;
        }

        double bonus = salary * bonusRate;
        System.out.println("Bonus Amount: " + bonus);
        System.out.println("Total Salary with Bonus: " + (salary + bonus));
        sa.close();
    }
}