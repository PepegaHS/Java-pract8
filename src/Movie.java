import java.time.LocalDate;
import java.util.Comparator;

public class Movie {
    //класс Movie с полями title, director, releaseYear, rating, genre и boxOffice.
    private String title;
    private String director;
    private int releaseYear;
    private int releaseMonth;
    private int releaseDay;
    private Double rating;
    private String genre;
    private Double boxOffice;
    private LocalDate releaseDate;

    public Movie(String title, String director, int releaseYear, int releaseMonth, int releaseDay, Double rating, String genre, Double boxOffice) {
        setTitle(title);
        setDirector(director);
        setReleaseYear(releaseYear);
        setReleaseMonth(releaseMonth);
        setReleaseDay(releaseDay);
        setRating(rating);
        setGenre(genre);
        setBoxOffice(boxOffice);
        setReleaseDate(releaseYear, releaseMonth, releaseDay);
    }

    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getDirector() {
        return director;
    }
    public void setDirector(String director) {
        this.director = director;
    }
    public int getReleaseYear() {
        return releaseYear;
    }
    public void setReleaseYear(int releaseYear) {
        this.releaseYear = releaseYear;
    }
    public void setReleaseMonth(int releaseMonth) {
        this.releaseMonth = releaseMonth;
    }
    public int getReleaseMonth() {
        return releaseMonth;
    }
    public void setReleaseDay(int releaseDay) {
        this.releaseDay = releaseDay;
    }
    public int getReleaseDay() {
        return releaseDay;
    }
    public Double getRating() {
        return rating;
    }
    public void setRating(Double rating) {
        this.rating = rating;
    }
    public String getGenre() {
        return genre;
    }
    public void setGenre(String genre) {

        this.genre = genre;
    }
    public Double getBoxOffice() {
        return boxOffice;
    }
    public void setBoxOffice(Double boxOffice) {
        this.boxOffice = boxOffice;
    }
    public void setReleaseDate(int ReleaseYear, int ReleaseMonth, int ReleaseDay) {
        this.releaseDate = LocalDate.of(ReleaseYear, ReleaseMonth, ReleaseDay);
    }
    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public void print() {
        System.out.println("-----------------------");
        System.out.println("Title: " + getTitle());
        System.out.println("Director: " + getDirector());
        System.out.println("ReleaseYear: " + getReleaseYear());
        System.out.println("ReleaseMonth: " + getReleaseMonth());
        System.out.println("ReleaseDay: " + getReleaseDay());
        System.out.println("Rating: " + getRating());
        System.out.println("Genre: " + getGenre());
        System.out.println("BoxOffice: " + getBoxOffice());
        System.out.println("ReleaseDate: " + getReleaseDate());
        System.out.println("-----------------------");
    }
}
