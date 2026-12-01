class ArmstrongBetween1And1000 {
    public static void main(String[] args) {
        for (int num = 1; num <= 1000; num++) {
            int digits = String.valueOf(num).length();
            int sum = 0;
            int temp = num;

            while (temp > 0) {
                int rem = temp % 10;
                sum += Math.pow(rem, digits);
                temp /= 10;
            }

            if (sum == num) {
                System.out.print(num + " ");
            }
        }
    }
}
