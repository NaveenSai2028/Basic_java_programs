class adding_gst{
    public static void main(String[] args) {
        double price = 1000.0; // Original price
        double gstRate = 18.0; // GST rate in percentage

        double gstAmount = (gstRate / 100) * price;
        double finalPrice = price + gstAmount;

        System.out.println("Original Price: " + price);
        System.out.println("GST Amount: " + gstAmount);
        System.out.println("Final Price after adding GST: " + finalPrice);
    }
}