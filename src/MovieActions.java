import java.util.*;
import java.time.LocalDate;

public class MovieActions {
    //2. Группировка: Подсчитайте средний рейтинг фильмов для каждого жанра, используя Map<String, Double>.



    //1. Фильтрация и сортировка: Найдите все фильмы, выпущенные после 2000 года, с рейтингом выше 8.0, и отсортируйте их по дате выпуска.
    static void task1(List<Movie> movieList, double requiredRating) {
        System.out.println("\n Задание 1");
        List<Movie> nativeMovies = new ArrayList<>();
        for (Movie movie : movieList) {
            if (movie.getReleaseYear() > 2000 && movie.getRating() > requiredRating) {
                nativeMovies.add(movie);
            }
        }

        Comparator <Movie> dateComparator = Comparator.comparing(
                Movie::getReleaseDate, (d1, d2) -> {
                    if (d1.isBefore(d2)){
                        return -1;
                    } else if (d1.isEqual(d2)) {
                        return 0;
                    }
                    return 1;
                }
        );

        nativeMovies.sort(dateComparator);

        for (Movie movie : nativeMovies) {
            movie.print();
        }
    }

    //2. Группировка: Подсчитайте средний рейтинг фильмов для каждого жанра, используя Map<String, Double>.
    static void task2(List<Movie> movieList) {
        System.out.println("\n Задание 2");

        Map<String, List<Double>> genreRatings = new HashMap<>();

        for (Movie movie : movieList) {
            genreRatings
                    .computeIfAbsent(movie.getGenre(), k -> new ArrayList<>())
                    .add(movie.getRating());
        }

        Map<String, Double> genreAvg = new HashMap<>();

        for (var entry : genreRatings.entrySet()) {
            double avg = entry.getValue()
                    .stream()
                    .mapToDouble(Double::doubleValue)
                    .average()
                    .orElse(0.0);

            genreAvg.put(entry.getKey(), avg);
        }

        for (var genre : genreAvg.keySet()) {
            System.out.println(genre + " -> " + genreAvg.get(genre));
        }
    }

    //3. Поиск: Найдите режиссера, снявшего наибольшее количество фильмов с рейтингом выше 7.0.
    static void task3(List<Movie> movieList, double requiredRating)
    {
        System.out.println("\n Задание 3");

        Map<String, Double> ratings = new HashMap<>();
        for (Movie movie : movieList)
        {
            if (movie.getRating() > requiredRating)
            {
                ratings.put(movie.getDirector(),
                ratings.containsKey( movie.getDirector() ) ? ratings.get(movie.getDirector()) + 1.0 : 0.0 + 1.0 );
            }
        }

        String bestDirector = ratings.keySet().iterator().next(); // Возвращает множество ключей - активирует итератор - берёт першее значение
        double rating = ratings.get(bestDirector);
        for (Map.Entry<String, Double> entry : ratings.entrySet())
        {
            if (entry.getValue() > rating)
            {
                rating = entry.getValue();
                bestDirector = entry.getKey();
            }
        }
        System.out.println("Лучший режиссёр: " + bestDirector + ", фильмов с рейтингом выше "+ requiredRating +" -> " + rating);
    }

    //4. Сортировка по кассовым сборам: Выведите список фильмов, отсортированных по кассовым сборам в порядке убывания, и добавьте информацию о жанре.
    static void task4(List<Movie> movieList){
        System.out.println("\n Задание 4");
        movieList.sort(Comparator.comparingDouble(Movie::getBoxOffice).reversed());
        for (Movie movie : movieList){
            System.out.println("Фильм: " + movie.getTitle() + ", сбор - " + movie.getBoxOffice() + ", жанр - " + movie.getGenre());
        }

    }




}

