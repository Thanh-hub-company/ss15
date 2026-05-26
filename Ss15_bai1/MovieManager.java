import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class MovieManager<T extends Movie> {
    private ArrayList<T> movieList;

    public MovieManager() {
        this.movieList = new ArrayList<>();
    }

    // Thêm phim mới
    public void addMovie(T movie) {
        // Kiểm tra id trùng
        for (T m : movieList) {
            if (m.getId() == movie.getId()) {
                System.out.println("❌ Lỗi: ID phim đã tồn tại! Vui lòng nhập ID khác.");
                return;
            }
        }
        movieList.add(movie);
        System.out.println("✅ Thêm phim \"" + movie.getTitle() + "\" thành công!");
    }

    // Sửa phim theo id
    public boolean updateMovie(int id, String title, String director,
                               java.time.LocalDate releaseDate, double rating) {
        for (T movie : movieList) {
            if (movie.getId() == id) {
                movie.setTitle(title);
                movie.setDirector(director);
                movie.setReleaseDate(releaseDate);
                movie.setRating(rating);
                System.out.println("✅ Cập nhật phim ID=" + id + " thành công!");
                return true;
            }
        }
        System.out.println("❌ Không tìm thấy phim với ID=" + id);
        return false;
    }

    // Xóa phim theo id
    public boolean deleteMovie(int id) {
        T toRemove = null;
        for (T movie : movieList) {
            if (movie.getId() == id) {
                toRemove = movie;
                break;
            }
        }
        if (toRemove != null) {
            movieList.remove(toRemove);
            System.out.println("✅ Đã xóa phim \"" + toRemove.getTitle() + "\" thành công!");
            return true;
        }
        System.out.println("❌ Không tìm thấy phim với ID=" + id);
        return false;
    }

    // Hiển thị danh sách phim
    public void displayAll() {
        if (movieList.isEmpty()) {
            System.out.println("📭 Danh sách phim trống.");
            return;
        }
        printHeader();
        for (T movie : movieList) {
            System.out.println(movie);
        }
        printFooter();
    }

    // Tìm kiếm phim theo tên (không phân biệt hoa thường)
    public void searchByTitle(String keyword) {
        List<T> results = movieList.stream()
                .filter(m -> m.getTitle().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());

        if (results.isEmpty()) {
            System.out.println("❌ Không tìm thấy phim với tên chứa \"" + keyword + "\"");
        } else {
            System.out.println("🔍 Kết quả tìm kiếm cho \"" + keyword + "\":");
            printHeader();
            results.forEach(System.out::println);
            printFooter();
        }
    }

    // Lọc phim theo rating > 8.0
    public void filterByHighRating() {
        List<T> results = movieList.stream()
                .filter(m -> m.getRating() > 8.0)
                .collect(Collectors.toList());

        if (results.isEmpty()) {
            System.out.println("📭 Không có phim nào có rating > 8.0");
        } else {
            System.out.println("⭐ Danh sách phim có rating > 8.0:");
            printHeader();
            results.forEach(System.out::println);
            printFooter();
        }
    }

    // Tìm phim theo id (dùng nội bộ)
    public T findById(int id) {
        for (T movie : movieList) {
            if (movie.getId() == id) return movie;
        }
        return null;
    }

    public ArrayList<T> getMovieList() {
        return movieList;
    }

    // In tiêu đề bảng
    private void printHeader() {
        String line = "+------+--------------------------------+----------------------+--------------+--------+";
        System.out.println(line);
        System.out.printf("| %-4s | %-30s | %-20s | %-12s | %-6s |%n",
                "ID", "Tên phim", "Đạo diễn", "Ngày phát hành", "Rating");
        System.out.println(line);
    }

    private void printFooter() {
        System.out.println("+------+--------------------------------+----------------------+--------------+--------+");
    }
}
