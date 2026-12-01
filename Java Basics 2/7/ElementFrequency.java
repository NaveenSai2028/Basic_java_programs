import java.util.Scanner;

class ElementFrequency {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter array size:");
        int n = sa.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sa.nextInt();
        }

        System.out.println("Enter element to find frequency:");
        int target = sa.nextInt();

        int freq = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] == target) {
                freq++;
            }
        }

        System.out.println("Frequency of " + target + ": " + freq);
        sa.close();
    }
}