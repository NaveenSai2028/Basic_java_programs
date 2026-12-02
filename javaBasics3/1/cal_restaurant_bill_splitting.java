import java.util.Scanner;
public class cal_restaurant_bill_splitting {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter total bill amount: ");
        double totalBill = scanner.nextDouble();

        System.out.print("Enter number of people: ");
        int numberOfPeople = scanner.nextInt();

        double amountPerPerson = totalBill / numberOfPeople;

        System.out.println("Each person should pay: Rs" + amountPerPerson);
    }
}
