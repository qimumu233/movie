package function;
import object.*;
import java.util.*;
import static function.Browse.*;

public class RecommendationEngine {
    
    // If true, returns watched movies; if false, returns unwatched (candidate) movies
    private List<Movies> getUsersWatchedMovies(Users user, List<Movies> moviesList, boolean test) {
        Set<String> watchedId = new HashSet<>();
        // Extract movie IDs from history records (format: MXXX@YYYY-MM-DD)
        for(String historyRecord : user.getHistory()) {
        	String movieId = historyRecord.substring(0,4);
        	watchedId.add(movieId);
        }
        
        List<Movies> watchedMovies = new ArrayList<>();
        List<Movies> candidateMovies = new ArrayList<>();
        // Separate watched and unwatched movies
        for(Movies movie: moviesList){
            if(!watchedId.contains(movie.getId())){
                candidateMovies.add(movie);
            }
            else {
            	watchedMovies.add(movie);
            }
        }
        if(test) {
        	return watchedMovies;
        }
        else {
        	return candidateMovies;
        }
    }

    // Validates input and triggers corresponding recommendation algorithm
    public void getRecommendations(Users user, Scanner sc, List<Movies> moviesList){
    	System.out.println("\n----- Get Recommendations (Enter \"previous\" anywhere to go back) -----");
    	System.out.println("Please enter the number of movies you want to recommend (1~20)");
    	String n = sc.nextLine();
    	System.out.println("Please enter the strategy of movies you want to recommend: | genre | rating | year |");
    	String strategy = sc.nextLine().toLowerCase();
    	if(n.equals("previous") || strategy.equals("previous")) {    // Return to previous menu
    	}
    	else {
    		try {
    			int N = Integer.parseInt(n);
    			// Validate number range (1-20) and strategy type
    			if(N>20 || N<1) {
    				throw new NumberFormatException();
    			}
    			if(!(strategy.equals("genre") || strategy.equals("rating") || strategy.equals("year"))) {
    				throw new NumberFormatException();
    			}
    			
    			// Get watched and candidate (unwatched) movies
    	        List<Movies> watchedMovies = getUsersWatchedMovies(user, moviesList, true);
    			List<Movies> candidateMovies = getUsersWatchedMovies(user, moviesList, false);
    			List<Movies> resultMovies = new ArrayList<>();
    			
    			// Trigger corresponding recommendation strategy
    	        if("genre".equalsIgnoreCase(strategy)){
    	        	resultMovies = recommendByGenre(N,candidateMovies,watchedMovies);
    	        } else if("rating".equalsIgnoreCase(strategy)){
    	        	resultMovies = recommendByRating(N,candidateMovies);
    	        } else if ("year".equalsIgnoreCase(strategy)) {
    	        	resultMovies = recommendByYear(N,candidateMovies);
    	        }
    	        browseMovie(resultMovies);      // Display recommendation results
    		}
    		catch(NumberFormatException e) {
    			System.out.println("Invalid number or strategy entered");
    		}
    	}
    }

    // Recommendation Strategy 1: Recommend movies matching user's favorite genre (most watched genre).
    private List<Movies> recommendByGenre(int N, List<Movies> candidateMovies, List<Movies> watchedMovies){
        Map<String, Integer> genreCountMap = new HashMap<>();     // Counts watch times per genre
        
        // Count genre occurrences in history
        for(Movies watchedMovie:watchedMovies) {
            if (watchedMovie != null) {
                String movieGenre = watchedMovie.getGenre();
                genreCountMap.put(movieGenre, genreCountMap.getOrDefault(movieGenre, 0) + 1);  // Increment count (default to 0 if genre not present)
            }
        }

        // Find favorite genre (highest count)
        String favoriteGenre = "";
        int maxCount = 0;
        Set<String> genres = genreCountMap.keySet();
        for(String genre: genres){
            int count = genreCountMap.get(genre);
            if(count > maxCount){
                maxCount = count;
                favoriteGenre = genre;
            }
        }
        
        // Filter candidates by favorite genre
        List<Movies> candidateMovies_fav = new ArrayList<>();
        for(Movies favorite : candidateMovies){
            if(favoriteGenre.equals(favorite.getGenre())){
                candidateMovies_fav.add(favorite);
            }
        }

        //Sort by rating (descending)
        Collections.sort(candidateMovies_fav, new Comparator<Movies>() {
            @Override
            public int compare(Movies m1, Movies m2) {
                return Double.compare(m2.getRating(),m1.getRating());
            }
        });
        
        // Return top N movies
        List<Movies> resultMovies = new ArrayList<>();
        for(int i=0; i<candidateMovies_fav.size()&& i<N; i++){
            resultMovies.add(candidateMovies_fav.get(i));
        }
        return resultMovies;
    }

    // Recommendation Strategy 2: Recommend highest-rated unwatched movies.
    private List<Movies> recommendByRating(int N, List<Movies> candidateMovies){
        Collections.sort(candidateMovies, new Comparator<Movies>() {
            @Override
            public int compare(Movies m1, Movies m2) {
                return Double.compare(m2.getRating(),m1.getRating());
            }
        });
        
        List<Movies> resultMovies = new ArrayList<>();
        for(int i=0; i<candidateMovies.size()&& i<N; i++){
            resultMovies.add(candidateMovies.get(i));
        }
        return resultMovies;
    }


    // Recommendation Strategy 3: Recommend latest unwatched movies.
    private List<Movies> recommendByYear(int N, List<Movies> candidateMovies){
        Collections.sort(candidateMovies, new Comparator<Movies>() {
            @Override
            public int compare(Movies m1, Movies m2) {
                return Double.compare(m2.getYear(),m1.getYear());
            }
        });
        List<Movies> resultMovies = new ArrayList<>();
        for(int i=0; i<candidateMovies.size()&& i<N; i++){
            resultMovies.add(candidateMovies.get(i));
        }
        return resultMovies;
    }
}