package function;
import object.*;
import java.io.*;
import java.util.*;
import static function.Tools.isValidMovieId;

public class CsvReader {
    // Loads movie data from movies.csv and converts to List<Movies>.
	public static List<Movies> loadMovies(String fileName) throws IOException{
        List<Movies> moviesList = new ArrayList<>();      // Initialize list to store Movie objects
        File file = new File(fileName);                   // Locate the movies.csv file
        Scanner input = new Scanner(file);
        try {
            // Validate header structure and required columns
            if (input.hasNextLine()) {
            	String line_first = input.nextLine().toLowerCase();
                String[] line_first_arr = line_first.split(",");
                if(line_first_arr.length!=5 || !(line_first_arr[0].equals("id") && line_first_arr[1].equals("title") && line_first_arr[2].equals("genre") && line_first_arr[3].equals("year") && line_first_arr[4].equals("rating"))) {
                	throw new IOException("Invalid format of the head of movies file");
                }
            }
            
            int i = 0;      // Number of lines
            while (input.hasNextLine()) {
            	i++;
            	String line = input.nextLine();
                String[] movieData = line.split(",");
                if(movieData.length!=5) {
                	throw new IndexOutOfBoundsException("Invalid movie data exists");
                }
                String id = movieData[0], title = movieData[1], genre = movieData[2];
                // Check whether the movieId has the correct format and arranged in ascending order starting from 1
                if(!isValidMovieId(id)||!(i==Integer.parseInt(id.substring(1)))) {
                	throw new IOException("Invalid movie data exists");
                }
                int year = Integer.parseInt(movieData[3]);
                double rating = Double.parseDouble(movieData[4]);
                // Check whether the year is between 1900 and 2100 and the rating is between 0 and 10
                if((year<1900 || year>2100)&&(rating<0 || rating>10)) {
                	throw new IOException("Invalid movie data exists");
                }
                Movies newMovie = new Movies(id, title, genre, year, rating);   // Create Movies instance
                moviesList.add(newMovie);                                       // Add movie to the list
            }
        } 
        catch (IOException ioe) {
            System.out.println(ioe.getMessage());
            throw ioe;
        }
        catch (IndexOutOfBoundsException ioe) {
        	System.out.println(ioe.getMessage());
            throw ioe;
        }
        catch (NumberFormatException ioe) {
        	System.out.println("Invalid movie data exists");
            throw ioe;
        }
        finally {
            if (input != null) {
                input.close();     // Ensure scanner is closed
            }
        }
        return moviesList;
    }
    
    // Loads user data from users.csv and converts to List<Users>.
    public static List<Users> loadUsers(String fileName) throws IOException{
        List<Users> usersList = new ArrayList<>();
        File file = new File(fileName);            // Locate the users.csv file
        Scanner input = new Scanner(file);
        try {
        	// Validate header structure
            if (input.hasNextLine()) {
            	String line_first = input.nextLine().toLowerCase();
                String[] line_first_arr = line_first.split(",");
                if(line_first_arr.length!=4 || !(line_first_arr[0].equals("username") && line_first_arr[1].equals("password") && line_first_arr[2].equals("watchlist") && line_first_arr[3].equals("history"))) {
                	throw new IOException("Invalid format of the head of users file");
                }
            }
            
            while (input.hasNextLine()) {
                String line = input.nextLine();
                String[] usersData = line.split(",");
                String username = usersData[0], password = usersData[1];
                if(username == null || password == null) {
                	throw new IOException("Blank username or password encountered");
                }
                
                List<String> watchlist;
                // Check if watchlist exists and is not empty
                if(usersData.length >= 3 && usersData[2] != null && !usersData[2].isEmpty()) {
                    watchlist = new ArrayList<>(Arrays.asList(usersData[2].split(";")));
                }
                else{
                    watchlist = new ArrayList<>();   // Empty list if no watchlist
                }
                
                List<String> history;
                // Check if history exists and is not empty
                if(usersData.length == 4 && usersData[3] != null && !usersData[3].isEmpty()){
                    history = new ArrayList<>(Arrays.asList(usersData[3].split(";")));
                }
                else {
                    history = new ArrayList<>();     // Empty list if no history
                }
                
                Users newUser = new Users(username, password, watchlist, history);  // Create Users instance
                usersList.add(newUser);
            }
        } 
        catch (IOException ioe) {
        	System.out.println(ioe.getMessage());
            throw ioe;
        }
        finally {
            if (input != null) {
                input.close();     // Ensure scanner is closed
            }
        }
        return usersList;
    }

    // Saves updated usersList back to users.csv
    // return true if save successful, false otherwise
    public static boolean saveUsers(String fileName, List<Users> usersList){
        try{
	        FileWriter file = new FileWriter(fileName);           // Create FileWriter for the file
	        BufferedWriter buffer = new BufferedWriter(file); 	  // Use BufferedWriter for efficiency
            buffer.write("username,password,watchlist,history");  // Write header line
            buffer.newLine();                                     // New line after header
	        for(Users users: usersList){
	        	// Convert watchlist to semicolon-separated string
	            String watchlistStr = "";
	            List<String> watchlist = users.getWatchlist();
	            for(int i=0; i< watchlist.size(); i++ ){
	                watchlistStr += watchlist.get(i);
	                if(i!= watchlist.size()-1){                   // Add ";" between elements (not after last)
	                    watchlistStr += ";";
	                }
	            }
	            // Convert history to semicolon-separated string
	            String historyStr = "";
	            List<String> history = users.getHistory();
	            for(int i =0; i< history.size(); i++){
	                historyStr += history.get(i);
	                if(i!= history.size()-1){        			  // Add ";" between elements (not after last)
	                    historyStr += ";";
	                }
	            }
	            // Compose user data line
	            String newUsersLine = users.getUsername() + "," + users.getPassword() +"," + watchlistStr + "," + historyStr;
	            buffer.write(newUsersLine);      				  // Write user line to file
	            buffer.newLine(); 				 				  // New line after each user
	        }
	        buffer.close();						 				  // Flush and close the writer
	        System.out.println("Data has been successfully updated");
	        return true;
	    }
	    catch (IOException ioe){
	        System.out.println(ioe.getMessage());
	        return false;
	    }
    }
}