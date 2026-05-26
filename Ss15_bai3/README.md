# Quản Lý Sản Phẩm & Đơn Hàng

Bài tập Java: Collection Framework, Generic, Exception Handling.

## Cấu trúc dự án

```
OrderManagement/
└── src/
    ├── exception/
    │   ├── InvalidPriceException.java     ← Checked Exception
    │   ├── ProductNotFoundException.java  ← Unchecked Exception
    │   └── OrderNotFoundException.java   ← Unchecked Exception
    ├── Product.java
    ├── ProductManager.java
    ├── Order.java
    ├── OrderManager.java
    └── Main.java
```

## Collection sử dụng

| Collection | Nơi dùng | Lý do chọn |
|---|---|---|
| `ArrayList<Product>` | Kho sản phẩm, sản phẩm trong đơn | Truy cập ngẫu nhiên nhanh (get by index) |
| `LinkedList<String>` | Change log | Thêm vào cuối / đầu liên tục (addLast) |
| `LinkedHashMap<String,Order>` | Kho đơn hàng | Giữ thứ tự thêm vào |
| `TreeMap<String,Double>` | Doanh thu | Tự sắp xếp theo mã đơn (key) |
| `HashMap` | Demo so sánh | Nhanh nhất, không quan tâm thứ tự |

## Exception Handling

| Exception | Loại | Khi nào ném |
|---|---|---|
| `InvalidPriceException` | **Checked** | Giá sản phẩm ≤ 0 |
| `ProductNotFoundException` | **Unchecked** | Không tìm thấy sản phẩm theo ID |
| `OrderNotFoundException` | **Unchecked** | Không tìm thấy đơn hàng theo mã |

**Checked Exception** (`InvalidPriceException`) → bắt gần nguồn, yêu cầu nhập lại ngay  
**Unchecked Exception** (`ProductNotFoundException`, `OrderNotFoundException`) → nổi bọt lên `main()` để bắt tập trung  
**Finally** → luôn chạy sau try-catch, dùng để log / đảm bảo tài nguyên  

## Cách duyệt Collection được dùng

- `for-each` – duyệt ArrayList hiển thị danh sách
- `for` truyền thống với index – `getProductById()`
- `Iterator` – xóa an toàn trong ArrayList, duyệt LinkedList log
- `entrySet()` – duyệt Map in danh sách đơn hàng
- `keySet()` – duyệt TreeMap báo cáo doanh thu

## Cách chạy

```bash
cd src
javac -d . exception/*.java *.java
java Main
```
