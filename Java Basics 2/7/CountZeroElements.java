import java.util.Scanner;

class CountZeroElements {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter array size:");
        int n = sa.nextInt();
        int[] arr = new int[n];

        int zeroCount = 0;
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sa.nextInt();
            if (arr[i] == 0) {
                zeroCount++;
            }
        }

        System.out.println("Number of zero elements: " + zeroCount);
        sa.close();
    }
}