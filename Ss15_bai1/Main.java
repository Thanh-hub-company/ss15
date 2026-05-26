import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final MovieManager<Movie> manager = new MovieManager<>();

    public static void main(String[] args) {
        // Thêm sẵn một vài phim mẫu
        manager.addMovie(new Movie(1, "Avengers: Endgame", "Anthony Russo",
                LocalDate.of(2019, 4, 26), 8.4));
        manager.addMovie(new Movie(2, "The Dark Knight", "Christopher Nolan",
                LocalDate.of(2008, 7, 18), 9.0));
        manager.addMovie(new Movie(3, "Inception", "Christopher Nolan",
                LocalDate.of(2010, 7, 16), 8.8));
        manager.addMovie(new Movie(4, "Parasite", "Bong Joon-ho",
                LocalDate.of(2019, 5, 30), 8.5));
        manager.addMovie(new Movie(5, "Spider-Man: No Way Home", "Jon Watts",
                LocalDate.of(2021, 12, 17), 7.9));

        int choice;
        do {
            printMenu();
            choice = readInt("👉 Nhập lựa chọn: ");
            System.out.println();

            switch (choice) {
                case 1 -> addMovie();
                case 2 -> updateMovie();
                case 3 -> deleteMovie();
                case 4 -> manager.displayAll();
                case 5 -> searchMovie();
                case 6 -> manager.filterByHighRating();
                case 0 -> System.out.println("👋 Thoát chương trình. Tạm biệt!");
                default -> System.out.println("⚠️  Lựa chọn không hợp lệ! Vui lòng nhập từ 0-6.");
            }
            System.out.println();
        } while (choice != 0);

        scanner.close();
    }

    // ===================== IN MENU =====================
    private static void printMenu() {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║       🎬 QUẢN LÝ PHIM               ║");
        System.out.println("╠══════════════════════════════════════╣");
        System.out.println("║  1. Thêm phim mới                   ║");
        System.out.println("║  2. Sửa thông tin phim              ║");
        System.out.println("║  3. Xóa phim                        ║");
        System.out.println("║  4. Hiển thị danh sách phim         ║");
        System.out.println("║  5. Tìm kiếm phim theo tên          ║");
        System.out.println("║  6. Lọc phim có rating > 8.0        ║");
        System.out.println("║  0. Thoát                           ║");
        System.out.println("╚══════════════════════════════════════╝");
    }

    // ===================== THÊM PHIM =====================
    private static void addMovie() {
        System.out.println("--- 📥 THÊM PHIM MỚI ---");
        int id = readInt("Nhập ID phim: ");
        System.out.print("Nhập tên phim: ");
        String title = scanner.nextLine().trim();
        System.out.print("Nhập tên đạo diễn: ");
        String director = scanner.nextLine().trim();
        LocalDate releaseDate = readDate("Nhập ngày phát hành (yyyy-MM-dd): ");
        double rating = readRating("Nhập rating (0.0 - 10.0): ");

        Movie movie = new Movie(id, title, director, releaseDate, rating);
        manager.addMovie(movie);
    }

    // ===================== SỬA PHIM =====================
    private static void updateMovie() {
        System.out.println("--- ✏️  SỬA THÔNG TIN PHIM ---");
        manager.displayAll();
        int id = readInt("Nhập ID phim cần sửa: ");

        Movie existing = manager.findById(id);
        if (existing == null) {
            System.out.println("❌ Không tìm thấy phim với ID=" + id);
            return;
        }

        System.out.println("📌 Thông tin hiện tại: " + existing);
        System.out.println("(Nhấn Enter để giữ nguyên giá trị cũ)");

        System.out.print("Tên phim mới [" + existing.getTitle() + "]: ");
        String title = scanner.nextLine().trim();
        if (title.isEmpty()) title = existing.getTitle();

        System.out.print("Đạo diễn mới [" + existing.getDirector() + "]: ");
        String director = scanner.nextLine().trim();
        if (director.isEmpty()) director = existing.getDirector();

        System.out.print("Ngày phát hành mới [" + existing.getReleaseDate() + "] (yyyy-MM-dd, Enter để bỏ qua): ");
        String dateStr = scanner.nextLine().trim();
        LocalDate releaseDate = existing.getReleaseDate();
        if (!dateStr.isEmpty()) {
            try {
                releaseDate = LocalDate.parse(dateStr);
            } catch (DateTimeParseException e) {
                System.out.println("⚠️  Định dạng ngày không hợp lệ, giữ nguyên ngày cũ.");
            }
        }

        System.out.print("Rating mới [" + existing.getRating() + "] (Enter để bỏ qua): ");
        String ratingStr = scanner.nextLine().trim();
        double rating = existing.getRating();
        if (!ratingStr.isEmpty()) {
            try {
                rating = Double.parseDouble(ratingStr);
                if (rating < 0 || rating > 10) {
                    System.out.println("⚠️  Rating phải từ 0.0 đến 10.0, giữ nguyên rating cũ.");
                    rating = existing.getRating();
                }
            } catch (NumberFormatException e) {
                System.out.println("⚠️  Giá trị rating không hợp lệ, giữ nguyên rating cũ.");
            }
        }

        manager.updateMovie(id, title, director, releaseDate, rating);
    }

    // ===================== XÓA PHIM =====================
    private static void deleteMovie() {
        System.out.println("--- 🗑️  XÓA PHIM ---");
        manager.displayAll();
        int id = readInt("Nhập ID phim cần xóa: ");
        System.out.print("⚠️  Bạn chắc chắn muốn xóa phim ID=" + id + "? (y/n): ");
        String confirm = scanner.nextLine().trim();
        if (confirm.equalsIgnoreCase("y")) {
            manager.deleteMovie(id);
        } else {
            System.out.println("❎ Hủy xóa phim.");
        }
    }

    // ===================== TÌM KIẾM PHIM =====================
    private static void searchMovie() {
        System.out.println("--- 🔍 TÌM KIẾM PHIM THEO TÊN ---");
        System.out.print("Nhập tên phim cần tìm: ");
        String keyword = scanner.nextLine().trim();
        if (keyword.isEmpty()) {
            System.out.println("⚠️  Từ khóa tìm kiếm không được để trống.");
            return;
        }
        manager.searchByTitle(keyword);
    }

    // ===================== HELPER METHODS =====================

    /**
     * Đọc số nguyên, bắt lỗi InputMismatchException nếu nhập không phải số
     */
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("⚠️  Lỗi: Vui lòng nhập một số nguyên hợp lệ!");
            }
        }
    }

    /**
     * Đọc ngày theo định dạng yyyy-MM-dd, bắt lỗi DateTimeParseException
     */
    private static LocalDate readDate(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return LocalDate.parse(input);
            } catch (DateTimeParseException e) {
                System.out.println("⚠️  Lỗi: Ngày không đúng định dạng yyyy-MM-dd. Vui lòng nhập lại!");
            }
        }
    }

    /**
     * Đọc rating (0.0 - 10.0), bắt lỗi NumberFormatException nếu nhập sai kiểu
     */
    private static double readRating(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(scanner.nextLine().trim());
                if (value < 0 || value > 10) {
                    System.out.println("⚠️  Lỗi: Rating phải nằm trong khoảng từ 0.0 đến 10.0!");
                } else {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.println("⚠️  Lỗi: Vui lòng nhập số thực hợp lệ cho rating (ví dụ: 8.5)!");
            }
        }
    }
}
