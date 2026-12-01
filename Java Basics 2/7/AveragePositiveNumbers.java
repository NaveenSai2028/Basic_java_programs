import java.util.Scanner;

class AveragePositiveNumbers {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter array size:");
        int n = sa.nextInt();
        int[] arr = new int[n];

        int sum = 0;
        int count = 0;

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sa.nextInt();
            if (arr[i] > 0) {
                sum += arr[i];
                count++;
            }
        }

        if (count > 0) {
            System.out.println("Average of positive numbers: " + ((double) sum / count));
        } else {
            System.out.println("No positive numbers found");
        }
        sa.close();
    }
}