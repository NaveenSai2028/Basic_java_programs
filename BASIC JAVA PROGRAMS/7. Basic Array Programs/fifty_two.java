import java.util.Scanner;

class fifty_two {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter array size:");
        int n = sa.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter elements:");
        int sum = 0;
        for (int i = 0; i < n; i++) {
            arr[i] = sa.nextInt();
            sum += arr[i];
        }

        System.out.println("Sum of array elements: " + sum);
        sa.close();
    }
}