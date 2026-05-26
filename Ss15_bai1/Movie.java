import java.time.LocalDate;

public class Movie {
    private int id;
    private String title;
    private String director;
    private LocalDate releaseDate;
    private double rating;

    public Movie(int id, String title, String director, LocalDate releaseDate, double rating) {
        this.id = id;
        this.title = title;
        this.director = director;
        this.releaseDate = releaseDate;
        this.rating = rating;
    }

    // Getters
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDirector() { return director; }
    public LocalDate getReleaseDate() { return releaseDate; }
    public double getRating() { return rating; }

    // Setters
    public void setTitle(String title) { this.title = title; }
    public void setDirector(String director) { this.director = director; }
    public void setReleaseDate(LocalDate releaseDate) { this.releaseDate = releaseDate; }
    public void setRating(double rating) { this.rating = rating; }

    @Override
    public String toString() {
        return String.format("| %-4d | %-30s | %-20s | %-12s | %-6.1f |",
                id, title, director, releaseDate.toString(), rating);
    }
}
