package exception;

// Unchecked Exception: Không tìm thấy đơn hàng
public class OrderNotFoundException extends RuntimeException {
    private String orderId;

    public OrderNotFoundException(String orderId) {
        super("Không tìm thấy đơn hàng với mã: " + orderId);
        this.orderId = orderId;
    }

    public String getOrderId() {
        return orderId;
    }
}
