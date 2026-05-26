import java.util.ArrayList;
import java.util.List;

public class Order {
    private int orderId;
    private String customerName;
    private List<Product> products; // ArrayList lưu sản phẩm trong đơn

    public Order(int orderId, String customerName) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.products = new ArrayList<>();
    }

    // ── Thêm sản phẩm vào đơn hàng ──────────────────────────────────
    public void addProduct(Product product) {
        products.add(product);
        System.out.printf("  [OK] Đã thêm \"%s\" vào đơn hàng ORD-%03d%n",
                product.getName(), orderId);
    }

    // ── Tính tổng tiền ───────────────────────────────────────────────
    public double calculateTotal() {
        double total = 0;
        for (Product p : products) {
            total += p.getPrice();
        }
        return total;
    }

    // ── In chi tiết đơn hàng ─────────────────────────────────────────
    public void printDetail() {
        System.out.println("  ┌─────────────────────────────────────────────────┐");
        System.out.printf("  │  Đơn hàng : ORD-%03d%-28s│%n", orderId, "");
        System.out.printf("  │  Khách hàng: %-35s│%n", customerName);
        System.out.println("  ├────┬──────────────────────────────┬──────────────┤");
        System.out.printf("  │ %-2s │ %-28s │ %-12s │%n", "No", "Sản phẩm", "Giá");
        System.out.println("  ├────┼──────────────────────────────┼──────────────┤");

        if (products.isEmpty()) {
            System.out.println("  │           Đơn hàng chưa có sản phẩm           │");
        } else {
            for (int i = 0; i < products.size(); i++) {
                Product p = products.get(i);
                System.out.printf("  │ %-2d │ %-28s │ %10.0f đ │%n",
                        i + 1, p.getName(), p.getPrice());
            }
        }

        System.out.println("  ├────┴──────────────────────────────┴──────────────┤");
        System.out.printf("  │  TỔNG CỘNG:%35.0f đ │%n", calculateTotal());
        System.out.println("  └─────────────────────────────────────────────────┘");
    }

    // Getter
    public int getOrderId() { return orderId; }
    public String getCustomerName() { return customerName; }
    public List<Product> getProducts() { return products; }

    @Override
    public String toString() {
        return String.format("ORD-%03d | %s | %d SP | %.0f VND",
                orderId, customerName, products.size(), calculateTotal());
    }
}
