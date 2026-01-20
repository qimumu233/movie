package function;
import java.util.*;
import object.*;
import static function.Tools.isValidMovieId;

public class Watchlist {
	
	// Adds a movie to user's watchlist (if not already present and ID is valid).
	public static void addWatchlist(Users user, Scanner sc, List<Movies> moviesList) {
		System.out.println("\n----- Add movie to watchlist (Enter \"previous\" anywhere to go back) -----");
		System.out.println("Please enter the movieID you want to add (e.g., M001).");
		String movieId = sc.nextLine().toUpperCase();
		List<String> watchlist = user.getWatchlist();    // Get original watchlist
		if(movieId.equals("PREVIOUS")) {           		 // Return to previous menu
		}
		else if (isValidMovieId(movieId, moviesList)){
			if(watchlist.contains(movieId)) {
				System.out.println("This movie is already in your watchlist.");
			}
			else {
				watchlist.add(movieId);
				user.setWatchlist(watchlist);
				System.out.printf("Movie added successfully: %s\n", movieId);
				viewWatchlist(user,moviesList);          // Show updated watchlist
			}
		}
	}
	
	// Removes a movie from user's watchlist (if present).
	public static void removeWatchlist(Users user, Scanner sc, List<Movies> moviesList) {
		System.out.println("\n----- Remove movie from watchlist (Enter \"previous\" anywhere to go back) -----");
		System.out.println("Please enter the movieID you want to remove (e.g., M001).");
		String movieId = sc.nextLine().toUpperCase();
		List<String> watchlist = user.getWatchlist();    // Get current watchlist
		if(movieId.equals("PREVIOUS")) {     			 // Return to previous menu
		}
		else if(!watchlist.contains(movieId)){
			System.out.printf("Movie %s does not exist in your watchlist.\n",movieId);
		}
		else {
			watchlist.remove(movieId);
			user.setWatchlist(watchlist);
			System.out.printf("Movie %s has been successfully removed from your watchlist\n", movieId);
			viewWatchlist(user,moviesList);				 // Show updated watchlist
		}
	}
	
	// Displays user's current watchlist with full movie details.
	public static void viewWatchlist(Users user, List<Movies> moviesList) {
		List<String> watchlist = user.getWatchlist();	 // Get current watchlist
		System.out.println("=========================================================================");
		System.out.println("Your current watchlist is as follows:");
		System.out.println("-------------------------------------------------------------------------");
		for(String s: watchlist) {
			System.out.println(moviesList.get(Integer.parseInt(s.substring(1))-1));		// Fetch movie object by ID (parse numeric part of ID)
		}
		System.out.println("=========================================================================");
	}
}
