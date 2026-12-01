import java.util.Scanner;

class SeparatePositiveNegative {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter array size:");
        int n = sa.nextInt();
        int[] arr = new int[n];

        int posCount = 0;
        int negCount = 0;

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sa.nextInt();
            if (arr[i] > 0) {
                posCount++;
            } else if (arr[i] < 0) {
                negCount++;
            }
        }

        int[] positive = new int[posCount];
        int[] negative = new int[negCount];
        int p = 0, neg = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] > 0) {
                positive[p++] = arr[i];
            } else if (arr[i] < 0) {
                negative[neg++] = arr[i];
            }
        }

        System.out.println("Positive elements:");
        for (int i = 0; i < posCount; i++) {
            System.out.print(positive[i] + " ");
        }

        System.out.println("\nNegative elements:");
        for (int i = 0; i < negCount; i++) {
            System.out.print(negative[i] + " ");
        }
        sa.close();
    }
}