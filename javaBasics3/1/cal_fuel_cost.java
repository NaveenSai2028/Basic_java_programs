
import java.util.Scanner;
public class cal_fuel_cost {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter distance (in kilometers): ");
        double distance = scanner.nextDouble();

        System.out.print("Enter fuel efficiency (in km/l): ");
        double fuelEfficiency = scanner.nextDouble();

        System.out.print("Enter fuel price (per liter): ");
        double fuelPrice = scanner.nextDouble();

        double fuelConsumed = distance / fuelEfficiency;
        double totalCost = fuelConsumed * fuelPrice;

        System.out.println("Total fuel cost for " + distance + " km: Rs" + totalCost);
    }
}
