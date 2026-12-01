import java.util.Scanner;
class cal_price_on_products_units{
public static void main(String[] args) {
    Scanner sp = new Scanner(System.in);
    System.out.println("Enter Product Name");
    String n = sp.nextLine();

    System.out.println("ENter Price of the proucts");
    int p = sp.nextInt();

    System.out.println("No,, of Units takes");
    int u = sp.nextInt();

    int res = p*u;
    System.out.println(n);
    System.out.println(res);
    sp.close();
}
}