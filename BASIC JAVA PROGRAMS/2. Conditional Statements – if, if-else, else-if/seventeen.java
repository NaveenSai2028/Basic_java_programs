import java.util.Scanner;

class seventeen {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter a Character:");
        char ch = sa.next().charAt(0);
        char lower = Character.toLowerCase(ch);

        if (lower == 'a' || lower == 'e' || lower == 'i' || lower == 'o' || lower == 'u') {
            System.out.println(ch + " is a Vowel");
        } else if (lower >= 'a' && lower <= 'z') {
            System.out.println(ch + " is a Consonant");
        } else {
            System.out.println("Not an alphabet character");
        }
        sa.close();
    }
}