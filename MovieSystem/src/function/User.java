package function;
import java.util.*;
import object.*;
import static function.Tools.setLegalPassword;
import java.time.LocalTime;

public class User {
	
	// Handles user login: verifies username and password against usersList.
	public static Users login(Scanner sc,List<Users> usersList) {
		boolean test_username = false;
		boolean test_password = false;
		
		// Loop until both username and password are valid
		while ((!test_username) || (!test_password)) {
			System.out.println("----- Login (Enter \"previous\" anywhere to go back) -----");
			System.out.println("Please enter your username");
			String username = sc.nextLine();
			System.out.println("Please enter your password");
			String password = sc.nextLine();
			
			// Return to the previous menu if "previous" is entered
			if(username.equals("previous")||password.equals("previous")) {
				return null;
			}
			
			// Check if username exists and password matches
			for(Users user: usersList) {
				if(user.getUsername().equals(username)) {
					test_username = true;
					if (user.getPassword().equals(password)) {
						test_password = true;
						System.out.print("Login successful!\t");
						// Get current hour for time-based greeting
						int hour = LocalTime.now().getHour();
						String timePeriod;
				        if (hour >= 6 && hour < 12) { timePeriod = "morning";}
				        else if (hour >= 12 && hour < 18) { timePeriod = "afternoon";}
				        else { timePeriod = "evening"; }
						System.out.printf("Good %s! User %s\n",timePeriod,username);
						return user;
					}
					else {
						System.out.println("Incorrect password");
					}
					break;
				}
			}
			if(!test_username) {
				System.out.println("User does not exist");
			}
		}
		return null;
	}
	
	// Handles new account creation: validates username and password, adds new user to usersList.
	public static void createAccount(Scanner sc, List<Users> usersList) {
		boolean test = true;
		while(test) {
			System.out.println("----- Create Accout (Enter \"previous\" anywhere to go back) -----");
			System.out.println("Password must be at least 6 characters long and contain both numbers and English letters.");
			System.out.println("Please enter a new username");
			String username = sc.nextLine();
			System.out.println("Please set your password");
			String password = sc.nextLine();
			System.out.println("Please re-enter your password to confirm");
			String password2 = sc.nextLine();
			
			// Cancel creation if "previous" is entered and return to previous menu
			if(username.equals("previous")||password.equals("previous")||password2.equals("previous")) {
				test = false;
				break;
			}
			if(username.isEmpty()) {
				System.out.println("Invalid username");
				continue;
			}
			// Validate password (using Tools.setLegalPassword)
			if(!setLegalPassword(password, password2)) {
				continue;
			}
			// Check if username already exists
			boolean repeat = false;
			for(Users user: usersList) {
				if(user.getUsername().equals(username)) {
					repeat = true;
					System.out.println("User already exists");
					break;
				}
			}
			if(repeat) {
				continue;
			}
			else {
				// Create new user with empty watchlist and history
				Users user = new Users(username, password, new ArrayList<>(), new ArrayList<>());
				usersList.add(user);
				test = false;
				System.out.printf("User has been successfully created: \"%s\"\n",username);
			}
		}
	}
}
