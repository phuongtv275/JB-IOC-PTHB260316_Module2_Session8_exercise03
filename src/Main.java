public class Main {
    static void main(String[] args) {
        System.out.println("--- KIỂM TRA LỚP CURRENCY CONVERTER ---");

        // 1. Thử chuyển đổi với tỉ giá mặc định
        int myMoneyVND = 500000;
        double usdValue = CurrencyConverter.toUSD(myMoneyVND);
        System.out.println(myMoneyVND + " VND = " + CurrencyConverter.formatUSD(usdValue) + " (Tỉ giá: " + CurrencyConverter.getRate() + ")");

        // 2. Cập nhật tỉ giá mới
        CurrencyConverter.setRate(24500.5);

        // 3. Chuyển đổi lại với tỉ giá mới
        double newUsdValue = CurrencyConverter.toUSD(myMoneyVND);
        System.out.println(myMoneyVND + " VND = " + CurrencyConverter.formatUSD(newUsdValue) + " (Tỉ giá mới: " + CurrencyConverter.getRate() + ")");

        // 4. Test các trường hợp nhập sai (Validation)
        System.out.println("\n--- TEST BẮT LỖI ---");
        CurrencyConverter.setRate(-500); // Thử set tỉ giá âm
        CurrencyConverter.toUSD(-10000);
    }
}
