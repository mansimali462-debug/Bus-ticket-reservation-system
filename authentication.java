package booking;
import java.util.*;
public class authentication extends User{
	String username, password, un, pw, tempPW;
	Scanner s = new Scanner(System.in);
		boolean  unValidate() {
		String unregex = "^(?=.*[a-z])" + "(?=.*[A-Z])" + "(?=.*[0-9])" + "(?=\\S+$).{6,20}$";
		return un.matches(unregex);
	}
	boolean pwValidate() {
		String pwregex = "^(?=.*[0-9])" + "(?=.*[a-z])(?=.*[A-Z])" + "(?=.*[@#$%^&+=])" + "(?=\\S+$).{8,20}$";
		return pw.matches(pwregex);
	}
	boolean authenticateUser(String u, String p) {
		if (username.equals(u) &&  password.equals(p))
			return true;
		else
			return false;
	}

	boolean validateUser() {
		if (pwValidate() == true &&  unValidate() == true) {
			return true;
		} else if (unValidate() == false ||  pwValidate() == false) {

			return false;
		}
		return true;
	}
	void registerUser() {
		System.out.print("Enter Username:");
		un = s.nextLine();
		System.out.print("Enter Password:");
		pw = s.nextLine();
		System.out.print("Confirm Password:");
		tempPW = s.nextLine();
		if (pw.equals(tempPW)) {
			if (validateUser() == true) {
				username =  un;
				password =  pw;
				System.out.println("Registered Successfully");
			} else
				System.out.println("Invalid Password or username");
		} else
			System.out.println("Password Mismatch");
	}
}