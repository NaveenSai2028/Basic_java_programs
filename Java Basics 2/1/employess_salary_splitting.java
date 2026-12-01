import java.util.Scanner;
class employess_salary_splitting{
    public static void main(String[] args) {
        Scanner sp = new Scanner(System.in);
        System.out.println("Enter the total CTC of the employee: ");
        double CTC   = sp.nextDouble();

         
        int months = 12;

        double m = CTC / months;
        System.out.println("The monthly salary of the employee is: " + m);


        double  gs = (10.0/100) * m; // Assuming 20% deductions
        System.out.println("The gross salary of the employee is: " + gs);

        double HRA = (20.0/100) * m; // Assuming 40% of gross salary is HRA
        System.out.println("The HRA of the employee is: " + HRA);
         
        double da = (70.0/100) * m;
        System.out.println("Direct Salary "+ da);

        sp.close();
    }
}
