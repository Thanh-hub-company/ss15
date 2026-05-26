import java.util.ArrayList;

public class SubjectManager<T extends Subject> {
    private ArrayList<T> subjects;

    public SubjectManager() {
        this.subjects = new ArrayList<>();
    }

    // =============================================
    // Thêm môn học
    // =============================================
    public void addSubject(T subject) {
        // Kiểm tra trùng mã môn học
        for (T s : subjects) {
            if (s.getCode().equalsIgnoreCase(subject.getCode())) {
                System.out.println("  [LỖI] Mã môn học \"" + subject.getCode() + "\" đã tồn tại!");
                return;
            }
        }
        subjects.add(subject);
        System.out.println("  [OK] Đã thêm môn học: " + subject.getName());
    }

    // =============================================
    // Xóa môn học theo code
    // =============================================
    public void removeSubject(String code) {
        boolean found = false;
        for (int i = 0; i < subjects.size(); i++) {
            if (subjects.get(i).getCode().equalsIgnoreCase(code)) {
                String removedName = subjects.get(i).getName();
                subjects.remove(i);
                System.out.println("  [OK] Đã xóa môn học: " + removedName + " (Mã: " + code + ")");
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("  [LỖI] Không tìm thấy môn học có mã: \"" + code + "\"");
        }
    }

    // =============================================
    // Hiển thị toàn bộ danh sách môn học
    // =============================================
    public void displaySubjects() {
        if (subjects.isEmpty()) {
            System.out.println("  Danh sách môn học trống.");
            return;
        }
        printHeader();
        for (T s : subjects) {
            System.out.println(s.toString());
        }
        printFooter();
        System.out.println("  Tổng số môn học: " + subjects.size());
    }

    // =============================================
    // Tìm kiếm môn học theo tên (không phân biệt hoa thường)
    // =============================================
    public void searchByName(String keyword) {
        boolean found = false;
        System.out.println("  Kết quả tìm kiếm cho từ khóa: \"" + keyword + "\"");

        for (T s : subjects) {
            if (s.getName().toLowerCase().contains(keyword.toLowerCase())) {
                if (!found) {
                    printHeader();
                }
                System.out.println(s.toString());
                found = true;
            }
        }

        if (found) {
            printFooter();
        } else {
            System.out.println("  Không có môn học phù hợp.");
        }
    }

    // =============================================
    // Lọc môn học có số tín chỉ > 3
    // =============================================
    public void filterByCredits() {
        boolean found = false;
        System.out.println("  Danh sách môn học có số tín chỉ > 3:");

        for (T s : subjects) {
            if (s.getCredits() > 3) {
                if (!found) {
                    printHeader();
                }
                System.out.println(s.toString());
                found = true;
            }
        }

        if (found) {
            printFooter();
        } else {
            System.out.println("  Không có môn học nào có số tín chỉ > 3.");
        }
    }

    // =============================================
    // Kiểm tra số tín chỉ hợp lệ (Exception Handling)
    // =============================================
    public static int validateCredits(int credits) throws IllegalArgumentException {
        if (credits < 0) {
            throw new IllegalArgumentException("Số tín chỉ không được âm! Giá trị nhập: " + credits);
        }
        if (credits > 10) {
            throw new IllegalArgumentException("Số tín chỉ không được vượt quá 10! Giá trị nhập: " + credits);
        }
        return credits;
    }

    // =============================================
    // Tiện ích in bảng
    // =============================================
    private void printHeader() {
        System.out.println("  +" + "-".repeat(10) + "+" + "-".repeat(32) + "+" + "-".repeat(10) + "+" + "-".repeat(14) + "+");
        System.out.printf("  | %-8s | %-30s | %-8s | %-12s |%n", "Mã MH", "Tên môn học", "Tín chỉ", "Ngày bắt đầu");
        System.out.println("  +" + "-".repeat(10) + "+" + "-".repeat(32) + "+" + "-".repeat(10) + "+" + "-".repeat(14) + "+");
    }

    private void printFooter() {
        System.out.println("  +" + "-".repeat(10) + "+" + "-".repeat(32) + "+" + "-".repeat(10) + "+" + "-".repeat(14) + "+");
    }
}
