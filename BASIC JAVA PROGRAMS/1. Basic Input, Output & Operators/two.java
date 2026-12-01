import java.util.Scanner;
class two{
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter 1st Number");
        int a = sa.nextInt();

        System.out.println("Enter 2nd Number");
        int b = sa.nextInt();

        System.out.println("Sum of numbers entered is :"+(a+b));
    }
}