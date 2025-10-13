import java.util.List;

public class NetFlixMatch {

    public record Movie(
            String title,
            String rating,
            boolean hdAvailable
    ){
    }

    public static void main(String[] args) {
        List<Movie> movies = List.of(
                new Movie("The Matrix", "R", true),
                new Movie("Inception", "PG-13", true),
                new Movie("Toy Story", "G", false),
                new Movie("The Godfather", "R", true),
                new Movie("Finding Nemo", "G", true)
        );

        // Is there any movie with rating "R"?
        boolean movieRatingR = movies.stream()
                .anyMatch(m -> m.rating().equals("R"));

        System.out.println("Any movie with rating R?: " + movieRatingR);

        // Are all the movies Available in HD?
        boolean moviesAvailable = movies.stream()
                .allMatch(Movie::hdAvailable);

        System.out.println("All movies available in HD?: " + moviesAvailable);

        // Are there no Star Wars movies?
        boolean noStarWarsMovies = movies.stream()
                .noneMatch(m -> m.title.equals("Star Wars"));

        System.out.println("No Star Wars movies: " + noStarWarsMovies);
    }
}
