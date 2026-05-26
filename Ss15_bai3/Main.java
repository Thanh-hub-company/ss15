import exception.InvalidPriceException;
import exception.OrderNotFoundException;
import exception.ProductNotFoundException;

import java.util.Scanner;

public class Main {

    static ProductManager productManager = new ProductManager();
    static OrderManager orderManager = new OrderManager();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // ── Dữ liệu mẫu ─────────────────────────────────────────────
        initSampleData();

        // ── Demo so sánh 3 loại Map ──────────────────────────────────
        OrderManager.demonstrateMaps();

        // ── Menu chính ───────────────────────────────────────────────
        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();
            System.out.println();

            try {
                switch (choice) {
                    case "1" -> menuProductList();
                    case "2" -> menuAddProduct();
                    case "3" -> menuRemoveProduct();
                    case "4" -> menuCreateOrder();
                    case "5" -> menuAddToOrder();
                    case "6" -> menuViewOrder();
                    case "7" -> orderManager.displayAllOrders();
                    case "8" -> orderManager.displayRevenueSorted();
                    case "9" -> productManager.displayChangeLog();
                    case "0" -> { System.out.println("  Thoát. Tạm biệt!"); running = false; }
                    default  -> System.out.println("  [LỖI] Lựa chọn không hợp lệ (0-9).");
                }
            } catch (ProductNotFoundException e) {
                // Unchecked – bắt tại tầng cao nhất
                System.out.println("  [LỖI SẢN PHẨM] " + e.getMessage());
            } catch (OrderNotFoundException e) {
                // Unchecked – bắt tại tầng cao nhất
                System.out.println("  [LỖI ĐƠN HÀNG] " + e.getMessage());
            } catch (Exception e) {
                System.out.println("  [LỖI KHÔNG XÁC ĐỊNH] " + e.getMessage());
            } finally {
                // Finally luôn chạy – dùng để đảm bảo tài nguyên / log
                System.out.println();
            }
        }
        scanner.close();
    }

    // ================================================================
    //  1. Hiển thị danh sách sản phẩm
    // ================================================================
    private static void menuProductList() {
        System.out.println("=== DANH SÁCH SẢN PHẨM ===");
        productManager.displayProducts();
    }

    // ================================================================
    //  2. Thêm sản phẩm – demo Checked Exception (InvalidPriceException)
    // ================================================================
    private static void menuAddProduct() {
        System.out.println("=== THÊM SẢN PHẨM ===");
        System.out.print("  ID       : ");
        int id = readInt();
        System.out.print("  Tên SP   : ");
        String name = scanner.nextLine().trim();

        // Vòng lặp xử lý Checked Exception – yêu cầu nhập lại
        while (true) {
            System.out.print("  Giá (VND): ");
            try {
                double price = Double.parseDouble(scanner.nextLine().trim());
                productManager.addProduct(id, name, price); // throws InvalidPriceException
                break;
            } catch (InvalidPriceException e) {
                // Checked Exception – bắt gần nguồn phát sinh
                System.out.println("  [LỖI GIÁ] " + e.getMessage() + " → Nhập lại.");
            } catch (NumberFormatException e) {
                System.out.println("  [LỖI] Vui lòng nhập số hợp lệ.");
            }
        }
    }

    // ================================================================
    //  3. Xóa sản phẩm – demo Unchecked Exception (ProductNotFoundException)
    // ================================================================
    private static void menuRemoveProduct() {
        System.out.println("=== XÓA SẢN PHẨM ===");
        System.out.print("  Nhập ID sản phẩm cần xóa: ");
        int id = readInt();
        // ProductNotFoundException (Unchecked) sẽ được bắt ở main()
        productManager.removeProduct(id);
    }

    // ================================================================
    //  4. Tạo đơn hàng mới
    // ================================================================
    private static void menuCreateOrder() {
        System.out.println("=== TẠO ĐƠN HÀNG ===");
        System.out.print("  Tên khách hàng: ");
        String customer = scanner.nextLine().trim();
        String orderId = orderManager.createOrder(customer);
        System.out.println("  → Mã đơn hàng của bạn: " + orderId);
    }

    // ================================================================
    //  5. Thêm sản phẩm vào đơn hàng
    // ================================================================
    private static void menuAddToOrder() {
        System.out.println("=== THÊM SẢN PHẨM VÀO ĐƠN HÀNG ===");
        System.out.print("  Mã đơn hàng (VD: ORD-001): ");
        String orderId = scanner.nextLine().trim().toUpperCase();

        System.out.print("  ID sản phẩm cần thêm   : ");
        int productId = readInt();

        // getProductById() throws ProductNotFoundException (Unchecked) nếu không thấy
        Product product = productManager.getProductById(productId);
        // addProductToOrder() throws OrderNotFoundException (Unchecked) nếu không thấy đơn
        orderManager.addProductToOrder(orderId, product);
    }

    // ================================================================
    //  6. Xem chi tiết một đơn hàng
    // ================================================================
    private static void menuViewOrder() {
        System.out.println("=== CHI TIẾT ĐƠN HÀNG ===");
        System.out.print("  Mã đơn hàng (VD: ORD-001): ");
        String orderId = scanner.nextLine().trim().toUpperCase();
        // throws OrderNotFoundException (Unchecked) nếu không thấy → bắt ở main()
        Order order = orderManager.getOrder(orderId);
        order.printDetail();
    }

    // ================================================================
    //  Dữ liệu mẫu – dùng try-catch nội bộ vì biết giá hợp lệ
    // ================================================================
    private static void initSampleData() {
        System.out.println("=== KHỞI TẠO DỮ LIỆU MẪU ===");
        String[][] products = {
            {"1", "Laptop Dell XPS 15",      "35000000"},
            {"2", "Chuột Logitech MX Master", "1500000"},
            {"3", "Bàn phím Keychron K2",     "2200000"},
            {"4", "Màn hình LG 27\" 4K",      "12000000"},
            {"5", "Tai nghe Sony WH-1000XM5", "8500000"},
        };

        for (String[] p : products) {
            try {
                productManager.addProduct(
                    Integer.parseInt(p[0]), p[1], Double.parseDouble(p[2])
                );
            } catch (InvalidPriceException e) {
                System.out.println("  [LỖI] " + e.getMessage());
            }
        }

        // Demo InvalidPriceException với giá âm
        System.out.println("\n  [Demo Checked Exception] Thử thêm sản phẩm giá âm:");
        try {
            productManager.addProduct(99, "Sản phẩm lỗi", -500);
        } catch (InvalidPriceException e) {
            System.out.println("  → Bắt được: " + e.getMessage());
        } finally {
            System.out.println("  → Finally: Kiểm tra giá luôn được thực thi.");
        }

        // Tạo đơn hàng mẫu
        System.out.println();
        String ord1 = orderManager.createOrder("Nguyễn Văn An");
        try {
            orderManager.addProductToOrder(ord1, productManager.getProductById(1));
            orderManager.addProductToOrder(ord1, productManager.getProductById(2));
        } catch (ProductNotFoundException | OrderNotFoundException e) {
            System.out.println("  [LỖI] " + e.getMessage());
        }

        String ord2 = orderManager.createOrder("Trần Thị Bích");
        try {
            orderManager.addProductToOrder(ord2, productManager.getProductById(3));
            orderManager.addProductToOrder(ord2, productManager.getProductById(4));
            orderManager.addProductToOrder(ord2, productManager.getProductById(5));
        } catch (ProductNotFoundException | OrderNotFoundException e) {
            System.out.println("  [LỖI] " + e.getMessage());
        }

        // Demo OrderNotFoundException
        System.out.println("\n  [Demo Unchecked Exception] Truy cập đơn hàng không tồn tại:");
        try {
            orderManager.getOrder("ORD-999");
        } catch (OrderNotFoundException e) {
            System.out.println("  → Bắt được: " + e.getMessage());
        }
        System.out.println();
    }

    // ── Tiện ích đọc số nguyên ───────────────────────────────────────
    private static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("  [LỖI] Nhập số nguyên hợp lệ: ");
            }
        }
    }

    // ── In menu ─────────────────────────────────────────────────────
    private static void printMenu() {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║    QUẢN LÝ SẢN PHẨM & ĐƠN HÀNG         ║");
        System.out.println("╠══════════════════════════════════════════╣");
        System.out.println("║  --- SẢN PHẨM ---                        ║");
        System.out.println("║  1. Hiển thị danh sách sản phẩm          ║");
        System.out.println("║  2. Thêm sản phẩm                        ║");
        System.out.println("║  3. Xóa sản phẩm theo ID                 ║");
        System.out.println("║  --- ĐƠN HÀNG ---                        ║");
        System.out.println("║  4. Tạo đơn hàng mới                     ║");
        System.out.println("║  5. Thêm sản phẩm vào đơn hàng           ║");
        System.out.println("║  6. Xem chi tiết đơn hàng                ║");
        System.out.println("║  7. Hiển thị tất cả đơn hàng             ║");
        System.out.println("║  --- BÁO CÁO ---                         ║");
        System.out.println("║  8. Báo cáo doanh thu (TreeMap)          ║");
        System.out.println("║  9. Lịch sử thay đổi (LinkedList)        ║");
        System.out.println("║  0. Thoát                                ║");
        System.out.println("╚══════════════════════════════════════════╝");
        System.out.print("  Chọn: ");
    }
}
