import java.util.Scanner;
class four{
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter 1st Number");
        int len = sa.nextInt();

        System.out.println("Enter 2nd Number");
        int wid = sa.nextInt();

        double area = len * wid;
        
        System.out.println("Area pf Rectangle : "+area);
        sa.close();
    }
}