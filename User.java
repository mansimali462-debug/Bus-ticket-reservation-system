package booking;
import java.util.*;
public class User extends Admin {
//String firstname,surname,middlename;
//Vector<int>bookedbus
	Vector<PassengerDetails>psgr = new Vector<PassengerDetails>();
	public boolean cancelBooking(int bId, int pos) {
		boolean found = false;
		if (psgr.get(pos).bookedBus.contains(bId)) {
			psgr.get(pos).bookedBus.removeElement(bId);
			for (int i = 0; i < bus.size(); i++) {
				if (bus.get(i).busId == bId) {
					found = true;
					bus.get(i).seats = bus.get(i).seats + 1;
					break;
				}
			}
		}
		return found;
	}
	public void printTicket(int psgrPos, int busPos) {
		System.out.println("----------------------------------------------------------------");
		System.out.println("                                " +
						   "Ticket");
		System.out.println("----------------------------------------------------------------");
		System.out.println("   " + "Name of Passenger:" + psgr.get(psgrPos).name);
		System.out.print("   " + "Age:" + psgr.get(psgrPos).age);
		System.out.println("    " + "Gender:" + psgr.get(psgrPos).gender);
		System.out.println("   " + "Bus_id:" + bus.get(busPos).busId);
		System.out.println("   " + "Source:" + bus.get(busPos).source);
		System.out.println("   " + "Destination:" + bus.get(busPos).destination);
		System.out.println("   " + "Price:" + bus.get(busPos).price);
		System.out.println("   " + "Time of Departure:" + bus.get(busPos).hour + ":" + bus.get(busPos).minute);
		System.out.println("----------------------------------------------------------------");
	}
	public void userMenuDesign() {
		System.out.println("-------------------------------------------------");
		System.out.println("|                  User Menu                    |");
		System.out.println("-------------------------------------------------");
		System.out.println("|             Enter a choice:                   |");
		System.out.println("|              1.Search Bus                     |");
		System.out.println("|              2.Book Bus                       |");
		System.out.println("|              3.Cancel Bus                     |");
		System.out.println("|              4.Print Ticket                   |");
		System.out.println("|              5.Display Schedule               |");
		System.out.println("|              6.Log Out                        |");
		System.out.println("-------------------------------------------------");
	}
	public void userMenu(String u) {
		int busPos = -1, psgrPos = -1, i, j, choice;
		int bId;
		boolean found = false;
		if (psgr.isEmpty() == false) {
			for (i = 0; i < psgr.size(); i++) {
				if (psgr.get(i).uname.equals(u)) {
					psgrPos = i;
					found = true;
					break;
				}
			}
			if (found == false) {
				psgr.addElement(new PassengerDetails());
				psgrPos = psgr.size() - 1;
				psgr.get(psgrPos).uname = u;
			}
		} else {
			psgr.addElement(new PassengerDetails());
			psgrPos++;
			psgr.get(psgrPos).uname = u;
		}
		boolean loop = true;

		while (loop) {
			userMenuDesign();
			found = false;
			System.out.println("Enter Choice:");
			choice = Integer.parseInt(s.nextLine());
			switch (choice) {
			case 1:
				String src, dest;
				System.out.println("Enter source");
				src = s.nextLine();
				System.out.println("Enter destination");
				dest = s.nextLine();
				for (i = 0; i < bus.size(); i++) {
					if (bus.get(i).searchBus(src, dest) == true)
						found = true;
					break;
				}
				checkBusNotFound(found);
				break;

			case 2:
				System.out.println("Enter bus id");
				bId = Integer.parseInt(s.nextLine());
				for (i = 0; i < bus.size(); i++) {
					if (bus.get(i).busId == bId) {
						psgr.get(psgrPos).bookedBus.addElement(new Integer(bId));
						found = true;
						psgr.get(psgrPos).inputPDetails();
						bus.get(i).seats = bus.get(i).seats - 1;
						break;
					}
				}
				if (checkBusNotFound(found)) {
					System.out.println("Bus Booked Successfully!!");
				}
				break;
			case 3:
				System.out.println("Enter bus id:");
				bId = Integer.parseInt(s.nextLine());
				found = cancelBooking(bId, psgrPos);
				if (checkBusNotFound(found))
					System.out.println("Booking of bus " + bId + " is Cancelled Successfully!!");
				break;
			case 4:
				for (i = 0; i < bus.size(); i++) {
					if (psgr.get(psgrPos).bookedBus.contains(bus.get(i).busId)) {
						found = true;
						printTicket(psgrPos, i);
					}
				}
				checkBusNotFound(found);
			break;
		case 5:
			if (bus.isEmpty() == true) {
				found = false;
				checkBusNotFound(found);
			} else {
				for (i = 0; i < bus.size(); i++)
					bus.get(i).displayAll();
			}
			break;
		case 6:
			loop = false;
			break;
			default:
				System.out.println("Wrong Input");
		}
	}
}
}