import java.util.Scanner;
class discountcal{
    public static void main(String[] args) {
        

Scanner sp = new Scanner (System.in);
System.out.println("Enter Total Price of the bill : ");
int b = sp.nextInt();
System.out.println("Enter the discount percentage : ");
double d = sp.nextDouble();
double res = (d/100)*b;
System.out.println("The discount amount is : " + res);
double finalprice = b - res;
System.out.println("The final price after discount is : " + finalprice);

sp.close();
    }


}