//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Movie> movies = new ArrayList<>();

        movies.add(new Movie("Побег из Шоушенка", "Фрэнк Дарабонт",
                1994, 9, 23, 9.3, "Драма", 58.3));

        movies.add(new Movie("Крёстный отец", "Фрэнсис Форд Коппола",
                1972, 3, 24, 9.2, "Криминал", 246.1));

        movies.add(new Movie("Тёмный рыцарь", "Кристофер Нолан",
                2008, 7, 18, 9.0, "Боевик", 1006.0));

        movies.add(new Movie("Начало", "Кристофер Нолан",
                2010, 7, 16, 8.8, "Научная фантастика", 836.8));

        movies.add(new Movie("Криминальное чтиво", "Квентин Тарантино",
                1994, 10, 14, 8.9, "Криминал", 213.9));

        movies.add(new Movie("Форрест Гамп", "Роберт Земекис",
                1994, 7, 6, 8.8, "Драма", 678.2));

        movies.add(new Movie("Матрица", "Лана Вачовски",
                1999, 3, 31, 8.7, "Научная фантастика", 467.2));

        movies.add(new Movie("Интерстеллар", "Кристофер Нолан",
                2014, 11, 7, 8.6, "Научная фантастика", 773.3));

        movies.add(new Movie("Король Лев", "Роджер Аллерс",
                1994, 6, 24, 8.5, "Анимация", 968.5));

        movies.add(new Movie("Властелин колец: Братство кольца",
                "Питер Джексон", 2001, 12, 19, 8.8, "Приключения", 898.2));

        MovieActions.task1(movies, 8.0);
        MovieActions.task2(movies);
        MovieActions.task3(movies, 7.0);
        MovieActions.task4(movies);
    }
}