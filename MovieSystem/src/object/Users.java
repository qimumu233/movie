package object;

import java.util.List;
import java.util.Scanner;
import static function.Tools.setLegalPassword;

// Model class representing a User with account information, watchlist and history.
public class Users {
    private String username,password;
    private List<String> watchlist,history;

    public Users(String username, String password, List<String> watchlist, List<String> history){
        this.username = username;
        this.password = password;
        this.watchlist = watchlist;
        this.history = history;
    }

    public String getUsername(){
        return username;
    }
    public String getPassword(){
        return password;
    }
    public List<String> getWatchlist(){
        return watchlist;
    }
    public List<String> getHistory(){
        return history;
    }
    
    public void setWatchlist(List<String> watchlist) {
    	this.watchlist = watchlist;
    }
    public void setHistory(List<String> history) {
    	this.history = history;
    }
    
    // Validates new username (not empty, not duplicate, not same as original).
    public void changeUsername(Scanner sc, List<Users> usersList) {
		boolean test = true;
		while(test) {
			System.out.println("----- Change your username (Enter \"previous\" anywhere to go back) -----");
			System.out.println("Please enter your password");
			String password = sc.nextLine();
			if(password.equals("previous")) {       	// return to the previous menu if "previous" entered
				test = false;
				break;
			}
			if(!password.equals(this.password)) {   	// Verify current password
				System.out.println("Incorrect password");
				continue;
			}
			
			System.out.println("Please enter a new username");
			String username = sc.nextLine();
			if(username.equals("previous")) { 			// return to the previous menu if "previous" entered
				test = false;
				break;
			}
			if(username.isEmpty()) {
				System.out.println("Invalid username");
				continue;
			}
			if(username.equals(this.username)) {
				System.out.println("The username cannot be the same as the original one.");
				continue;
			}
			
			// Check for duplicate username
			boolean repeat = false;
			for(Users test_user: usersList) {
				if(test_user.getUsername().equals(username)) {
					repeat = true;
					System.out.println("User already exists");
					break;
				}
			}
			if(repeat) {
				continue;
			}
			else {
				this.username = username;
				test = false;
				System.out.println("Username updated successfully");
			}
		}
	}
    
    // Validates new password using Tools.setLegalPassword
    public void changePassword(Scanner sc) {
		boolean test = true;
		while(test) {
			System.out.println("----- Change your password (Enter \"previous\" anywhere to go back) -----");
			System.out.println("Please enter your original password");
			String original_password = sc.nextLine();
			if(original_password.equals("previous")) { 							// return to the previous menu if "previous" entered
				test = false;
				break;
			}
			if(!original_password.equals(this.password)) {     					// Verify original password
				System.out.println("Incorrect password");
				continue;
			}
			else {
				System.out.println("Please enter your new password");
				String password = sc.nextLine();
				System.out.println("Please re-enter your password to confirm");
				String password2 = sc.nextLine();
				if(password.equals("previous")||password2.equals("previous")) {	// Cancel if "previous" is entered and return to the previous menu
					test = false;
					break;
				}
				if(!setLegalPassword(password, password2)) {					// Validate new password
					continue;
				}
				test = false;
				this.password = password;
				System.out.println("Password updated successfully");
			}
		}
	}
}
