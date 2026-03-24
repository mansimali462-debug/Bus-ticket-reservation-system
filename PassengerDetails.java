package booking;
import java.util.*;
public class PassengerDetails {
	Scanner s = new Scanner(System.in);
	String firstname, surname, middlename, uname, name;
	int age;
	String gender, g;
	Vector<Integer> bookedBus = new Vector<Integer>();
	public void inputPDetails() {
		System.out.println("Enter Name:-");
		System.out.print("Surname:");
		surname = s.nextLine();
		System.out.print("First name:");
		firstname = s.nextLine();
		System.out.print("Middle name:");
		middlename = s.nextLine();
		name = surname + " " + firstname + " " + middlename;
		System.out.print("Gender(M/F):");
		g = s.nextLine();
		if (g.charAt(0)=='M' ||g.charAt(0)=='m'|| g.charAt(0) == 'F'|| g.charAt(0)=='f')
			gender = g;
		else System.out.println("Invalid Gender");
	
		System.out.print("Age:");
		age = Integer.parseInt(s.nextLine());
		if (age <= 0)
			System.out.println("Invalid Age!!");
		
	}

}