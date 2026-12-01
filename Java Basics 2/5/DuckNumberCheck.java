import java.util.Scanner;

class DuckNumberCheck {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter a Number:");
        String numStr = sa.next();

        boolean isDuck = false;
        if (numStr.charAt(0) != '0') {
            for (int i = 1; i < numStr.length(); i++) {
                if (numStr.charAt(i) == '0') {
                    isDuck = true;
                    break;
                }
            }
        }

        if (isDuck) {
            System.out.println(numStr + " is a Duck Number");
        } else {
            System.out.println(numStr + " is not a Duck Number");
        }
        sa.close();
    }
}