import java.util.Scanner;

class twenty_one {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter First Number:");
        double a = sa.nextDouble();

        System.out.println("Enter Second Number:");
        double b = sa.nextDouble();

        System.out.println("Enter Operator (+, -, *, /):");
        char op = sa.next().charAt(0);

        switch (op) {
            case '+':
                System.out.println("Result: " + (a + b));
                break;
            case '-':
                System.out.println("Result: " + (a - b));
                break;
            case '*':
                System.out.println("Result: " + (a * b));
                break;
            case '/':
                if (b != 0) {
                    System.out.println("Result: " + (a / b));
                } else {
                    System.out.println("Cannot divide by zero");
                }
                break;
            default:
                System.out.println("Invalid operator");
        }
        sa.close();
    }
}