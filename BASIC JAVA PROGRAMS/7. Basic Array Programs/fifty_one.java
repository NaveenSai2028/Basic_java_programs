import java.util.Scanner;

class fifty_one {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        int[] arr = new int[10];

        System.out.println("Enter 10 elements:");
        for (int i = 0; i < 10; i++) {
            arr[i] = sa.nextInt();
        }

        System.out.println("Array elements:");
        for (int i = 0; i < 10; i++) {
            System.out.print(arr[i] + " ");
        }
        sa.close();
    }
}