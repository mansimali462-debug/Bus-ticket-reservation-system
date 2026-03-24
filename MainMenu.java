package booking;
import java.util.*;
public class MainMenu extends authentication {
	public void MainMenuDesign() {
		System.out.println("-------------------------------------------------");
		System.out.println("|               " + "Login & Registration" + "            |");
		System.out.println("-------------------------------------------------");
		System.out.println("|" + "              " + "Enter a choice:" + "                  " + "|");
		System.out.println("|" + "                  " + "1.Register" + "                   " + "|");
		System.out.println("|" + "                  " + "2.Login" + "                      " + "|");
		System.out.println("|" + "                  " + "3.Exit" + "                       " + "|");
		System.out.println("-------------------------------------------------");
	}
	public void Menu() throws NumberFormatException {

		int i, choice, pos = -1;
		Vector<authentication> user = new Vector<authentication>();
		boolean loop = true,found=false;
		while (loop) {
			MainMenuDesign();
			choice = Integer.parseInt(s.nextLine());
			switch (choice) {
			case 1:
				user.addElement(new authentication());
				++pos;
				user.get(pos).registerUser();
				if (user.get(pos).validateUser() == false) {
					user.remove(pos);
					--pos;
				}
				for (i = 0; i < user.size(); i++) {
					if (pos != i) {
						if (user.get(pos).username.equals(user.get(i).username)) {
							System.out.println("User with this username already exist!!");
							user.remove(pos);
							--pos;
						}
					}
				}
				break;

			case 2:
				System.out.print("Enter Username:");
				String u = s.nextLine();
				System.out.print("Enter Password:");
				String p = s.nextLine();
				if (u.equals("Admin12") && p.equals("Admin12@")){
					adminMenu();
					System.out.println("Login Successful");
					found=true;
				}
				else {
					for (i = 0; i < user.size(); i++) {
						if (user.get(i).authenticateUser(u, p)) {
							System.out.println("Login Successful");
							found = true;
							userMenu(u);
							break;
						}
					}
				}	
			if (found == false)
						System.out.println("Invalid Username or Password");
				break;
			case 3:
				loop = false;
				break;
			default:
				System.out.println("Wrong Input");

			}
		}
	}
}