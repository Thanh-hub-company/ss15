import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        SubjectManager<Subject> manager = new SubjectManager<>();
        Scanner scanner = new Scanner(System.in);

        // ── Dữ liệu mẫu ban đầu ──────────────────────────────────────
        manager.addSubject(new Subject("OOP101", "Lập trình hướng đối tượng", 3, "01/09/2024"));
        manager.addSubject(new Subject("DSA202", "Cấu trúc dữ liệu và Giải thuật", 4, "15/09/2024"));
        manager.addSubject(new Subject("WEB303", "Lập trình Web", 3, "01/10/2024"));
        manager.addSubject(new Subject("DB404", "Cơ sở dữ liệu", 4, "10/09/2024"));
        manager.addSubject(new Subject("AI505", "Trí tuệ nhân tạo", 2, "20/09/2024"));

        // ── Menu chính ────────────────────────────────────────────────
        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("╔══════════════════════════════════════╗");
            System.out.println("║      QUẢN LÝ MÔN HỌC - MENU         ║");
            System.out.println("╠══════════════════════════════════════╣");
            System.out.println("║  1. Hiển thị danh sách môn học       ║");
            System.out.println("║  2. Thêm môn học                     ║");
            System.out.println("║  3. Xóa môn học theo mã              ║");
            System.out.println("║  4. Tìm kiếm môn học theo tên        ║");
            System.out.println("║  5. Lọc môn học (tín chỉ > 3)        ║");
            System.out.println("║  0. Thoát                            ║");
            System.out.println("╚══════════════════════════════════════╝");
            System.out.print("  Chọn chức năng: ");

            String choice = scanner.nextLine().trim();
            System.out.println();

            switch (choice) {
                case "1":
                    System.out.println("=== DANH SÁCH MÔN HỌC ===");
                    manager.displaySubjects();
                    break;

                case "2":
                    System.out.println("=== THÊM MÔN HỌC ===");
                    addSubjectFromInput(manager, scanner);
                    break;

                case "3":
                    System.out.println("=== XÓA MÔN HỌC ===");
                    System.out.print("  Nhập mã môn học cần xóa: ");
                    String removeCode = scanner.nextLine().trim();
                    manager.removeSubject(removeCode);
                    break;

                case "4":
                    System.out.println("=== TÌM KIẾM MÔN HỌC THEO TÊN ===");
                    System.out.print("  Nhập từ khóa tìm kiếm: ");
                    String keyword = scanner.nextLine().trim();
                    manager.searchByName(keyword);
                    break;

                case "5":
                    System.out.println("=== LỌC MÔN HỌC THEO TÍN CHỈ ===");
                    manager.filterByCredits();
                    break;

                case "0":
                    System.out.println("  Thoát chương trình. Tạm biệt!");
                    running = false;
                    break;

                default:
                    System.out.println("  [LỖI] Lựa chọn không hợp lệ. Vui lòng chọn từ 0 đến 5.");
            }
        }

        scanner.close();
    }

    // =============================================
    // Nhập thông tin môn học từ bàn phím
    // Có xử lý ngoại lệ cho số tín chỉ
    // =============================================
    private static void addSubjectFromInput(SubjectManager<Subject> manager, Scanner scanner) {
        System.out.print("  Mã môn học (code)   : ");
        String code = scanner.nextLine().trim();

        System.out.print("  Tên môn học (name)  : ");
        String name = scanner.nextLine().trim();

        // Xử lý ngoại lệ số tín chỉ
        int credits = 0;
        boolean validCredits = false;
        while (!validCredits) {
            System.out.print("  Số tín chỉ (credits): ");
            try {
                String input = scanner.nextLine().trim();
                int inputCredits = Integer.parseInt(input);

                // Gọi phương thức kiểm tra → ném ngoại lệ nếu không hợp lệ
                credits = SubjectManager.validateCredits(inputCredits);
                validCredits = true;

            } catch (NumberFormatException e) {
                System.out.println("  [LỖI] Vui lòng nhập số nguyên hợp lệ!");
            } catch (IllegalArgumentException e) {
                System.out.println("  [LỖI] " + e.getMessage() + " → Vui lòng nhập lại (0 - 10).");
            }
        }

        System.out.print("  Ngày bắt đầu (dd/MM/yyyy): ");
        String startDate = scanner.nextLine().trim();

        Subject newSubject = new Subject(code, name, credits, startDate);
        manager.addSubject(newSubject);
    }
}
