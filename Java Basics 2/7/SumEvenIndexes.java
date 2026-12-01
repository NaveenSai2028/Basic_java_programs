import java.util.Scanner;

class SumEvenIndexes {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter array size:");
        int n = sa.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sa.nextInt();
        }

        int sum = 0;
        for (int i = 0; i < n; i += 2) {
            sum += arr[i];
        }

        System.out.println("Sum of elements at even indexes: " + sum);
        sa.close();
    }
}