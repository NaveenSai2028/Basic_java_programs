class TwoDigitPermutations {
    public static void main(String[] args) {
        int[] digits = {1, 2, 3};

        System.out.println("Two-digit numbers without repeating digits:");
        for (int i = 0; i < digits.length; i++) {
            for (int j = 0; j < digits.length; j++) {
                if (i != j) {
                    System.out.print((digits[i] * 10 + digits[j]) + " ");
                }
            }
        }
    }
}