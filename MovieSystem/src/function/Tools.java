package function;

import java.util.List;
import object.Movies;

public class Tools {
	
	// Validates movie ID format (MXXX: 1 letter'M' + 3 digits) and existence in moviesList.
	protected static boolean isValidMovieId(String movieId, List<Movies> moviesList) {
		if(movieId.length()==4 && movieId.charAt(0)=='M') {
			try {
				int id = Integer.parseInt(movieId.substring(1));	// Parse numeric part (XXX)
				moviesList.get(id-1);								// Check if movie exists in list
				return true;
			}
			catch(NumberFormatException e) {
				System.out.println("The format of the movieID is incorrect.");
				return false;
			}
			catch(java.lang.IndexOutOfBoundsException e) {
				System.out.println("The movie you are trying to add does not exist.");
				return false;
			}
		}
		else {
			System.out.println("The format of the movieID is incorrect.");
			return false;
		}
	}
	
	// Validates movie ID format (MXXX: 1 letter'M' + 3 digits) without checking existence.
	protected static boolean isValidMovieId(String movieId) {
		if(movieId.length()==4 && movieId.charAt(0)=='M') {
			try {
				Integer.parseInt(movieId.substring(1));				// Parse numeric part (XXX)
				return true;
			}
			catch(NumberFormatException e) {
				System.out.println("The format of the movieID is incorrect.");
				return false;
			}
		}
		else {
			System.out.println("The format of the movieID is incorrect.");
			return false;
		}
	}
	
	// Validates password
	public static boolean setLegalPassword(String password, String password2) {
		if(password.isEmpty()||password2.isEmpty()) {
			System.out.println("Invalid password");
			return false;
		}
		if(!password.equals(password2)) {
			System.out.println("The two passwords do not match");
			return false;
		}
		if(password.length()<6) {
			System.out.println("The password must be at least six characters long");
			return false;
		}
		
		// Check for presence of letters and numbers
		boolean test_password_abc = false, test_password_123 = false;
		for(char c:password.toCharArray()) {
			if((c >= 'A' && c <= 'Z')||(c >= 'a' && c <= 'z')) {
				test_password_abc = true;
			}
			if(c >= '0' && c <= '9') {
				test_password_123 = true;
			}
		}
		if(!test_password_abc || !test_password_123) {
			System.out.println("The password must contain both letters and numbers");
			return false;
		}
		
		return true;
	}
}
