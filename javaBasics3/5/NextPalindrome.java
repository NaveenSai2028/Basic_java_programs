import java.util.Scanner;

class NextPalindrome {
    static boolean isPalindrome(int n) {
        int original = n;
        int reversed = 0;
        while (n > 0) {
            reversed = reversed * 10 + (n % 10);
            n /= 10;
        }
        return original == reversed;
    }

    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num = sa.nextInt();

        int candidate = num + 1;
        while (!isPalindrome(candidate)) {
            candidate++;
        }

        System.out.println("Next palindrome number: " + candidate);
        sa.close();
    }
}