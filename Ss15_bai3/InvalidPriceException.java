package exception;

// Checked Exception: Giá sản phẩm không hợp lệ (≤ 0)
public class InvalidPriceException extends Exception {
    private double price;

    public InvalidPriceException(double price) {
        super("Giá sản phẩm không hợp lệ: " + price + ". Giá phải lớn hơn 0!");
        this.price = price;
    }

    public double getPrice() {
        return price;
    }
}
