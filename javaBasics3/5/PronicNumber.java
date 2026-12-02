import java.util.Scanner;

class PronicNumber {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num = sa.nextInt();

        boolean isPronic = false;
        for (int i = 0; i * (i + 1) <= num; i++) {
            if (i * (i + 1) == num) {
                isPronic = true;
                break;
            }
        }

        System.out.println(isPronic ? "Pronic Number" : "Not a Pronic Number");
        sa.close();
    }
}