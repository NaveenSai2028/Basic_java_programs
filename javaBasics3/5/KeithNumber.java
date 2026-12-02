import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

class KeithNumber {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num = sa.nextInt();

        List<Integer> terms = new ArrayList<>();
        int temp = num;
        while (temp > 0) {
            terms.add(temp % 10);
            temp /= 10;
        }
        Collections.reverse(terms);

        int d = terms.size();
        int nextTerm = 0;
        while (nextTerm < num) {
            nextTerm = 0;
            for (int i = terms.size() - d; i < terms.size(); i++) {
                nextTerm += terms.get(i);
            }
            terms.add(nextTerm);
        }

        System.out.println(nextTerm == num && num >= 10 ? "Keith Number" : "Not a Keith Number");
        sa.close();
    }
}