# Quản Lý Môn Học – Subject Management

Bài tập thực hành Java: Generic, Collection, Exception Handling.

## Cấu trúc dự án

```
SubjectManagement/
└── src/
    ├── Subject.java         # Lớp môn học
    ├── SubjectManager.java  # Lớp quản lý generic
    └── Main.java            # Chương trình chính + menu
```

## Chức năng

| Chức năng | Mô tả |
|-----------|-------|
| Hiển thị danh sách | In toàn bộ môn học ra bảng |
| Thêm môn học | Nhập code, name, credits, startDate |
| Xóa môn học | Xóa theo mã, báo lỗi nếu không tìm thấy |
| Tìm kiếm theo tên | Tìm kiếm không phân biệt hoa/thường |
| Lọc theo tín chỉ | Hiển thị các môn có credits > 3 |
| Xử lý ngoại lệ | `throw`/`catch` khi credits < 0 hoặc > 10 |

## Kỹ thuật sử dụng

- **Generic**: `SubjectManager<T extends Subject>`
- **Collection**: `ArrayList<T>`
- **Vòng lặp**: `for-each`, `for` truyền thống với index
- **Cờ boolean**: biến `found` để kiểm tra kết quả tìm kiếm
- **Exception Handling**: `throw new IllegalArgumentException(...)` + `try-catch`

## Cách chạy

```bash
# Biên dịch
cd src
javac Subject.java SubjectManager.java Main.java

# Chạy
java Main
```

## Ví dụ Exception Handling

```java
// Trong SubjectManager.java
public static int validateCredits(int credits) throws IllegalArgumentException {
    if (credits < 0) {
        throw new IllegalArgumentException("Số tín chỉ không được âm!");
    }
    if (credits > 10) {
        throw new IllegalArgumentException("Số tín chỉ không được vượt quá 10!");
    }
    return credits;
}

// Trong Main.java – bắt ngoại lệ và yêu cầu nhập lại
while (!validCredits) {
    try {
        int inputCredits = Integer.parseInt(scanner.nextLine().trim());
        credits = SubjectManager.validateCredits(inputCredits);
        validCredits = true;
    } catch (NumberFormatException e) {
        System.out.println("[LỖI] Vui lòng nhập số nguyên hợp lệ!");
    } catch (IllegalArgumentException e) {
        System.out.println("[LỖI] " + e.getMessage());
    }
}
```
