import java.util.Scanner;

class MinimumCurrencyNotes {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter the amount:");
        int amount = sa.nextInt();

        int[] denominations = {500, 200, 100, 50, 20, 10, 5, 2, 1};
        int totalNotes = 0;

        for (int note : denominations) {
            int count = amount / note;
            if (count > 0) {
                System.out.println("₹" + note + " : " + count);
                totalNotes += count;
                amount %= note;
            }
        }

        System.out.println("Total minimum notes/coins required: " + totalNotes);
        sa.close();
    }
}