import exception.OrderNotFoundException;

import java.util.*;

public class OrderManager {

    // LinkedHashMap: lưu thứ tự thêm vào – dùng làm kho chính
    private Map<String, Order> orderMap = new LinkedHashMap<>();

    // TreeMap: sắp xếp theo key (mã đơn) – dùng khi cần báo cáo có thứ tự
    private TreeMap<String, Double> revenueByOrder = new TreeMap<>();

    private int nextOrderId = 1;

    // ── Tạo đơn hàng mới ────────────────────────────────────────────
    public String createOrder(String customerName) {
        String orderId = String.format("ORD-%03d", nextOrderId++);
        Order order = new Order(Integer.parseInt(orderId.substring(4)), customerName);
        orderMap.put(orderId, order);
        System.out.println("  [OK] Đã tạo đơn hàng: " + orderId + " cho " + customerName);
        return orderId;
    }

    // ── Thêm sản phẩm vào đơn hàng (throws nếu không tìm thấy đơn) ─
    public void addProductToOrder(String orderId, Product product) {
        Order order = getOrder(orderId); // throws OrderNotFoundException nếu không có
        order.addProduct(product);
        revenueByOrder.put(orderId, order.calculateTotal());
    }

    // ── Lấy đơn hàng theo mã ────────────────────────────────────────
    public Order getOrder(String orderId) {
        Order order = orderMap.get(orderId);
        if (order == null) {
            throw new OrderNotFoundException(orderId); // Unchecked
        }
        return order;
    }

    // ── Hiển thị tất cả đơn hàng ────────────────────────────────────
    public void displayAllOrders() {
        if (orderMap.isEmpty()) {
            System.out.println("  Chưa có đơn hàng nào.");
            return;
        }
        System.out.println("  +----------+-------------------+------+------------------+");
        System.out.printf("  | %-8s | %-17s | %-4s | %-16s |%n",
                "Mã đơn", "Khách hàng", "SP", "Tổng tiền");
        System.out.println("  +----------+-------------------+------+------------------+");

        // Duyệt Map bằng entrySet()
        for (Map.Entry<String, Order> entry : orderMap.entrySet()) {
            Order o = entry.getValue();
            System.out.printf("  | %-8s | %-17s | %-4d | %14.0f đ |%n",
                    entry.getKey(), o.getCustomerName(),
                    o.getProducts().size(), o.calculateTotal());
        }
        System.out.println("  +----------+-------------------+------+------------------+");
        System.out.println("  Tổng số đơn: " + orderMap.size());
    }

    // ── Báo cáo doanh thu (TreeMap – sắp xếp theo mã đơn) ───────────
    public void displayRevenueSorted() {
        System.out.println("  === DOANH THU THEO ĐƠN HÀNG (Sắp xếp tăng dần theo mã) ===");
        if (revenueByOrder.isEmpty()) {
            System.out.println("  Chưa có dữ liệu doanh thu.");
            return;
        }
        double grandTotal = 0;
        // Duyệt TreeMap bằng keySet()
        for (String key : revenueByOrder.keySet()) {
            double rev = revenueByOrder.get(key);
            System.out.printf("  %-8s → %,14.0f đ%n", key, rev);
            grandTotal += rev;
        }
        System.out.printf("  %s%n", "─".repeat(32));
        System.out.printf("  %-8s → %,14.0f đ%n", "TỔNG", grandTotal);
    }

    // ── So sánh 3 loại Map (demo học thuật) ─────────────────────────
    public static void demonstrateMaps() {
        System.out.println("\n  === SO SÁNH 3 LOẠI MAP ===");

        // HashMap: không đảm bảo thứ tự
        Map<String, String> hashMap = new HashMap<>();
        hashMap.put("B001", "Chuột");
        hashMap.put("A002", "Bàn phím");
        hashMap.put("C003", "Màn hình");
        System.out.print("  HashMap (không thứ tự)     : ");
        for (String k : hashMap.keySet()) System.out.print(k + " ");
        System.out.println();

        // LinkedHashMap: giữ thứ tự thêm vào
        Map<String, String> linkedMap = new LinkedHashMap<>();
        linkedMap.put("B001", "Chuột");
        linkedMap.put("A002", "Bàn phím");
        linkedMap.put("C003", "Màn hình");
        System.out.print("  LinkedHashMap (thứ tự thêm): ");
        for (String k : linkedMap.keySet()) System.out.print(k + " ");
        System.out.println();

        // TreeMap: sắp xếp theo key
        Map<String, String> treeMap = new TreeMap<>();
        treeMap.put("B001", "Chuột");
        treeMap.put("A002", "Bàn phím");
        treeMap.put("C003", "Màn hình");
        System.out.print("  TreeMap (sắp xếp theo key) : ");
        for (String k : treeMap.keySet()) System.out.print(k + " ");
        System.out.println();
    }

    public Map<String, Order> getOrderMap() { return orderMap; }
}
