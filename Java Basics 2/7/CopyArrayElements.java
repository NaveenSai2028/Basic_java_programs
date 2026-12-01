import java.util.Scanner;

class CopyArrayElements {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter array size:");
        int n = sa.nextInt();
        int[] source = new int[n];
        int[] destination = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            source[i] = sa.nextInt();
            destination[i] = source[i];
        }

        System.out.println("Copied array elements:");
        for (int i = 0; i < n; i++) {
            System.out.print(destination[i] + " ");
        }
        sa.close();
    }
}