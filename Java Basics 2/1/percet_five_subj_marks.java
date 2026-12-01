/**
 * percet_five_subj_marks
 */
public class percet_five_subj_marks {

        public static void main(String[] args) {
            int sub1=90;
            int sub2=88;
            int sub3=46;
            int sub4=76;
            int sub5=67;

            int total= sub1+sub2+sub3+sub4+sub5;
            double res = total/5;

            System.out.println("Total Marks "+total);
            System.out.println("Result in percentage "+res);
        }
}