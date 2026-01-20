package launcher;

import java.util.*;

import object.*;
import function.CsvReader;
import function.RecommendationEngine;
import static function.CsvReader.saveUsers;
import static function.Browse.*;
import static function.Watchlist.*;
import static function.History.*;
import static function.User.*;

public class Main {
	public static void main(String[] args) {
		List<Movies> moviesList = null;
		List<Users> usersList = null;
		
		// Load movie and user data from CSV files
		try {
	         moviesList = CsvReader.loadMovies("data/movies.csv");
	         usersList = CsvReader.loadUsers("data/users.csv");
	    } 
		catch (Exception e) { 				// Catch all exceptions during data loading
	         System.exit(1); 				// Exit with non-zero code on failure
	    }
		
		Scanner sc = new Scanner(System.in);
		boolean test_exit = false;
		
		// start menu loop (login/register/exit)
		while(!test_exit) {
			System.out.println("----- Welcome to the Movie Recommendation and Tracker System! -----\nWould you like to log in, create a new account, or exit? Please enter: |login| |create| |exit|");
			String start = sc.nextLine().toLowerCase();
			switch (start){
				case "create":{             // Trigger register
					createAccount(sc, usersList);
					break;
				}
				case "exit":{
					test_exit = true; 		// Exit start menu loop
					break;
				}
				case "login":{              // Trigger login
					Users user = login(sc, usersList);
					if(user == null) {		// Return to start menu if login is canceled
						break;
					}
					else {   				// Logged in status
						boolean test_login = true;
						// Display initial data after login
						browseMovie(moviesList);
						viewWatchlist(user,moviesList);
						viewHistory(user,moviesList);
						while(test_login) { // Post-login operation loop
							System.out.println("\nWould you like to [Case-insensitive]\n| add movie to watchlist(AddWatchlist) | remove movie from watchlist(RemoveWatchlist) |\n| mark movie as watched(Mark) | get recommendations(Recommendation) |\n| browse movies(BrowseMovies) | view watchlist(ViewWatchlist)       | view history(ViewHistory) |\n| change username(Username)   | change password(Password)           | log out(logout) | ?\n"
									+ "Please enter the operation corresponding to the one in the parentheses.");
							String operation = sc.nextLine().toLowerCase();
							
							// Handle post-login operations
							switch(operation) {
								case "addwatchlist":{
									addWatchlist(user,sc,moviesList);
									break;
								}
								case "removewatchlist":{
									removeWatchlist(user,sc,moviesList);
									break;
								}
								case "mark":{
									markMovie(user,sc, moviesList);
									break;
								}
								case "recommendation":{
									RecommendationEngine recommendationEngine = new RecommendationEngine();
									recommendationEngine.getRecommendations(user, sc, moviesList);
									break;
								}
								case "browsemovies":{
									browseMovie(moviesList);
									break;
								}
								case "viewwatchlist":{
									viewWatchlist(user,moviesList);
									break;
								}
								case "viewhistory":{
									viewHistory(user,moviesList);
									break;
								}
								case "username":{
									user.changeUsername(sc, usersList);
									break;
								}
								case "password":{
									user.changePassword(sc);
									break;
								}
								case "logout":{
									test_login = false;        // Exit post-login loop
									break;
								}
								default:{
									System.out.println("Invalid operation");
									break;
								}
							}
						}
					}
					break;
				}
				default:{
					System.out.println("Invalid operation");
					break;
				}
			}
		}
		sc.close();
		
		// Save updated user data to CSV
		if(saveUsers("data/users.csv", usersList)) {
			System.out.println("Program exited successfully");
		}
		else {
			System.out.println("Data update failed");
		}
		System.exit(0);
	}
}
