import java.util.Scanner;

class LeftRotateByOne {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter array size:");
        int n = sa.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sa.nextInt();
        }

        if (n > 1) {
            int first = arr[0];
            for (int i = 0; i < n - 1; i++) {
                arr[i] = arr[i + 1];
            }
            arr[n - 1] = first;
        }

        System.out.println("Array after left rotation:");
        for (inṁt i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        sa.close();
    }
}