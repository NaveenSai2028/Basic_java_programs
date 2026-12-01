import java.util.Scanner;

class CommonArrayElements {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter size of first array:");
        int n1 = sa.nextInt();
        int[] arr1 = new int[n1];
        System.out.println("Enter elements of first array:");
        for (int i = 0; i < n1; i++) {
            arr1[i] = sa.nextInt();
        }

        System.out.println("Enter size of second array:");
        int n2 = sa.nextInt();
        int[] arr2 = new int[n2];
        System.out.println("Enter elements of second array:");
        for (int i = 0; i < n2; i++) {
            arr2[i] = sa.nextInt();
        }

        System.out.println("Common elements:");
        for (int i = 0; i < n1; i++) {
            boolean alreadyPrinted = false;
            for (int k = 0; k < i; k++) {
                if (arr1[i] == arr1[k]) {
                    alreadyPrinted = true;
                    break;
                }
            }
            if (alreadyPrinted) {
                continue;
            }
            for (int j = 0; j < n2; j++) {
                if (arr1[i] == arr2[j]) {
                    System.out.print(arr1[i] + " ");
                    break;
                }
            }
        }
        sa.close();
    }
}