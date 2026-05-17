public class CurrencyConverter {
    private static double r;

    public CurrencyConverter() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public static void setRate(double r) {
        if (r <= 0 ) {
            System.out.println("Lỗi: Tỉ giá phải là một số dương lớn hơn 0!");
        } else {
            CurrencyConverter.r = r;
            System.out.println("Đã cập nhật tỉ giá mới: 1 USD = " + r + " VND");
        }
    }

    public static double getRate() {
        return r;
    }

    public static double toUSD(int vnd) {
        if (r <= 0) {
            System.out.println("Lỗi: Số tiền VND cần chuyển đổi không được nhỏ hơn 0!");
            return 0.0;
        } else {
            return vnd / r;
        }
    }

    public static String formatUSD(double usd) {
        return String.format("$%.2f", usd);
    }
}
