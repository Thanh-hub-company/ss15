import exception.InvalidPriceException;
import exception.ProductNotFoundException;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class ProductManager {

    // ArrayList: truy cập ngẫu nhiên nhanh – dùng làm kho chính
    private List<Product> productList = new ArrayList<>();

    // LinkedList: thêm/xóa đầu-cuối nhanh – dùng làm log thay đổi
    private LinkedList<String> changeLog = new LinkedList<>();

    // ── Thêm sản phẩm ───────────────────────────────────────────────
    public void addProduct(int id, String name, double price) throws InvalidPriceException {
        // Kiểm tra ID trùng
        for (Product p : productList) {
            if (p.getId() == id) {
                System.out.println("  [LỖI] ID " + id + " đã tồn tại!");
                return;
            }
        }
        Product product = new Product(id, name, price); // throws InvalidPriceException
        productList.add(product);
        changeLog.addLast("THÊM  | ID=" + id + " | " + name);
        System.out.printf("  [OK] Đã thêm: %s (%.0f VND)%n", name, price);
    }

    // ── Xóa sản phẩm theo ID ────────────────────────────────────────
    // throws Unchecked Exception nếu không tìm thấy
    public void removeProduct(int id) {
        boolean found = false;
        // Dùng Iterator để xóa an toàn trong vòng lặp
        Iterator<Product> it = productList.iterator();
        while (it.hasNext()) {
            Product p = it.next();
            if (p.getId() == id) {
                changeLog.addLast("XÓA   | ID=" + id + " | " + p.getName());
                it.remove();
                System.out.println("  [OK] Đã xóa sản phẩm ID=" + id + ": " + p.getName());
                found = true;
                break;
            }
        }
        if (!found) {
            throw new ProductNotFoundException(id); // Unchecked
        }
    }

    // ── Hiển thị danh sách ──────────────────────────────────────────
    public void displayProducts() {
        if (productList.isEmpty()) {
            System.out.println("  Danh sách sản phẩm trống.");
            return;
        }
        printHeader();
        // Duyệt bằng for-each
        for (Product p : productList) {
            System.out.println("  " + p);
        }
        printFooter();
        System.out.println("  Tổng: " + productList.size() + " sản phẩm");
    }

    // ── Lấy sản phẩm theo ID ────────────────────────────────────────
    public Product getProductById(int id) {
        // Duyệt bằng for truyền thống
        for (int i = 0; i < productList.size(); i++) {
            if (productList.get(i).getId() == id) {
                return productList.get(i);
            }
        }
        throw new ProductNotFoundException(id);
    }

    // ── Hiển thị lịch sử thay đổi (LinkedList) ──────────────────────
    public void displayChangeLog() {
        System.out.println("  === LỊCH SỬ THAY ĐỔI (LinkedList) ===");
        if (changeLog.isEmpty()) {
            System.out.println("  Chưa có thay đổi nào.");
            return;
        }
        // Duyệt bằng Iterator
        Iterator<String> it = changeLog.iterator();
        int idx = 1;
        while (it.hasNext()) {
            System.out.println("  " + (idx++) + ". " + it.next());
        }
    }

    public List<Product> getProductList() { return productList; }

    private void printHeader() {
        System.out.println("  +------+------------------------------+-------------------+");
        System.out.printf("  | %-4s | %-28s | %-17s |%n", "ID", "Tên sản phẩm", "Đơn giá");
        System.out.println("  +------+------------------------------+-------------------+");
    }

    private void printFooter() {
        System.out.println("  +------+------------------------------+-------------------+");
    }
}
