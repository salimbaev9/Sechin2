import enums.Genre;
import models.Actor;
import models.Move;
import models.Producer;
import service.serviceimpl.MovieFindableServiceImpl;
import service.serviceimpl.MovieSortableServiceImpl;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
        MovieFindableServiceImpl findService = new MovieFindableServiceImpl();
        MovieSortableServiceImpl sortService = new MovieSortableServiceImpl();

        // Создаём пример фильмов
        Actor a1 = new Actor("Tom Hanks", "Hero");
        Actor a2 = new Actor("Leonardo DiCaprio", "Detective");
        Producer p1 = new Producer("Steven", "Spielberg");

        Move m1 = new Move("Action Movie", LocalDate.of(2020, 5, 20), Genre.ACTION, p1, Arrays.asList(a1, a2));
        findService.addMovie(m1);

        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("Выберите действие: 1-Поиск 2-Сортировка 3-Выход");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            if (choice == 3) break;

            if (choice == 1) {
                System.out.println("Введите имя фильма/актёра/режиссёра/жанр/роль:");
                String input = sc.nextLine();
                Move result = findService.findMovieByFullNameOrPartName(input);
                if (result != null) System.out.println(result);
                else System.out.println("Не найдено!");

            }

            if (choice == 2) {
                System.out.println("Сортировка по: name/year/producer");
                String sortBy = sc.nextLine();
                System.out.println("asc или desc?");
                String order = sc.nextLine();
                List<Move> movies = findService.getAllMovies();
                switch (sortBy.toLowerCase()) {
                    case "name": sortService.sortMovieByName(movies, order); break;
                    case "year": sortService.sortByYear(movies, order); break;
                    case "producer": sortService.sortByProducer(movies, order); break;
                }
                movies.forEach(System.out::println);
            }
        }
        sc.close();
    }

