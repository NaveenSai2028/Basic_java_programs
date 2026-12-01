import java.util.Scanner;
import java.lang.Math;
class five{
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter Radius");
        double r = sa.nextDouble();

       
double area = Math.PI * r * r;
        
        System.out.println("Area of circle : "+area);
        
    }
}