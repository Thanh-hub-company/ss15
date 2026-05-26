package exception;

// Unchecked Exception: Không tìm thấy sản phẩm
public class ProductNotFoundException extends RuntimeException {
    private int productId;

    public ProductNotFoundException(int productId) {
        super("Không tìm thấy sản phẩm với ID: " + productId);
        this.productId = productId;
    }

    public int getProductId() {
        return productId;
    }
}
