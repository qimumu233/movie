package function;

import java.util.List;
import object.Movies;

public class Browse {
	// Displays all movies in the table with headers (id, genre, year, rating, title).
	public static void browseMovie(List<Movies> moviesList) {
		System.out.println("=========================================================================");
		System.out.println("The list of movies is as follows:");
		System.out.println("-------------------------------------------------------------------------");
		System.out.printf("%-4s\t%-9s\t%-4s\t%-3s\t%s\n","id","genre","year","rating","title");
		for(Movies movie : moviesList) {
			System.out.println(movie);
		}
		System.out.println("=========================================================================\n");
	}
}
