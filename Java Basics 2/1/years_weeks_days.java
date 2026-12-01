import java.util.Scanner;
class years_weeks_days{

    public static void main(String[] args) {
Scanner sp = new Scanner (System.in);
System.out.println("Enter Days : ");
int d = sp.nextInt();
int years = d/365;
int weeks = (d%365)/7;
int days = (d%365)%7;

System.out.println("Years : " + years);
System.out.println("Weeks : " + weeks);
System.out.println("Days : " + days);
sp.close();
}
}