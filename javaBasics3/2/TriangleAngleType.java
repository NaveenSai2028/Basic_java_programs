import java.util.Scanner;

class TriangleAngleType {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter three angles:");
        int a1 = sa.nextInt();
        int a2 = sa.nextInt();
        int a3 = sa.nextInt();

        if (a1 > 0 && a2 > 0 && a3 > 0 && (a1 + a2 + a3 == 180)) {
            if (a1 == 90 || a2 == 90 || a3 == 90) {
                System.out.println("Valid Right-angled Triangle");
            } else if (a1 > 90 || a2 > 90 || a3 > 90) {
                System.out.println("Valid Obtuse-angled Triangle");
            } else {
                System.out.println("Valid Acute-angled Triangle");
            }
        } else {
            System.out.println("Invalid Triangle");
        }
        sa.close();
    }
}