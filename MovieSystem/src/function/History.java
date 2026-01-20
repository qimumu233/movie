package function;
import java.util.*;
import object.*;
import java.time.LocalDate;

import static function.Tools.isValidMovieId;
import static function.Watchlist.*;

public class History {
	// Marks a movie as watched: adds to history (with current date) and removes from watchlist (if present).
	// Supports "previous" command to return to function menu
	public static void markMovie(Users user, Scanner sc, List<Movies> moviesList) {
		System.out.println("\n----- Mark movie as watched (Enter \"previous\" anywhere to go back) -----");
		System.out.println("Please enter the movieID you want to mark as watched (e.g., M001).");
		String movieId = sc.nextLine().toUpperCase();
		List<String> watchlist = user.getWatchlist();
		if(movieId.equals("PREVIOUS")) {   					// Return to previous menu
		}
		else if(isValidMovieId(movieId, moviesList)) {		// if false, isValidMovieId() will output a prompt
			if(watchlist.contains(movieId)) {
				watchlist.remove(movieId);
				user.setWatchlist(watchlist);
				System.out.printf("Movie %s has been removed from your watchlist.\n",movieId);
			}
			List<String> history = user.getHistory();
			history.add(movieId + "@" + LocalDate.now());   // Format: MovieID@YYYY-MM-DD
			user.setHistory(history);
			System.out.printf("Movie %s has been added to your history.\n",movieId);
			viewWatchlist(user,moviesList);                 // Show updated watchlist
			viewHistory(user,moviesList);					// Show updated history
		}
	}
	
	// Displays user's history in a formatted table in detail.
	public static void viewHistory(Users user, List<Movies> moviesList) {
		List<String> history = user.getHistory();
		System.out.println("=========================================================================");
		System.out.println("Your current history is as follows:");
		System.out.println("-------------------------------------------------------------------------");
		for(String s: history) {
			System.out.printf("%s\t",s.substring(5));
			System.out.println(moviesList.get(Integer.parseInt(s.substring(1,4))-1));
		}
		System.out.println("=========================================================================");
	}
}
