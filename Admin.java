package booking;
import java.util.*;
public class Admin extends Bus {
	Vector<Bus> bus = new Vector<Bus>();
	public boolean checkBusNotFound(boolean found) {
		if (found == false)
			System.out.println("No bus found!!");
		return found;
	}
	public void adminMenuDesign() {
		System.out.println("-------------------------------------------------");
		System.out.println("|                    " + "Admin Menu" + "                 |");
		System.out.println("-------------------------------------------------");
		System.out.println("|" + "               " + "Enter a choice:" + "                 " + "|");
		System.out.println("|" + "                 " + "1.Add Bus" + "                     " + "|");
		System.out.println("|" + "                 " + "2.Delete Bus" + "                  " + "|");
		System.out.println("|" + "                 " + "3.Update Bus" + "                  " + "|");
		System.out.println("|" + "                 " + "4.Search Bus" + "                  " + "|");
		System.out.println("|" + "                 " + "5.Display Schedule" + "            " + "|");
		System.out.println("|" + "                 " + "6.Log Out" + "                     " + "|");
		System.out.println("-------------------------------------------------");
	}

	public void adminMenu() {

		int busPos = -1, i, choice;
		int bId;
		boolean loop = true;
		while (loop) {
			boolean found = false;
			adminMenuDesign();
			System.out.println("Enter Choice:");
			choice = Integer.parseInt(s.nextLine());
			switch (choice) {
			case 1:
				bus.addElement(new Bus());
				++busPos;
				bus.get(busPos).insertBus();
				for (i = 0; i < bus.size(); i++) {
					if (busPos != i) {
						if (bus.get(busPos).busId == bus.get(i).busId) {
							System.out.println("Bus with " + bus.get(busPos).busId + " already exist!!");
							bus.remove(busPos);
							--busPos;
							found = true;
						}
					}
				}
				if (found == false)
					System.out.println("Bus Inserted Successfully!!");
					break;

			case 2:
				System.out.print("Enter Bus id:");
				bId = Integer.parseInt(s.nextLine());
				for (i = 0; i < bus.size(); i++) {
					if (bus.get(i).deleteBus(bId) == true) {
						bus.remove(i);
						--busPos;
						found = true;
						break;
					}
				}
				if (checkBusNotFound(found) == true) {
					System.out.println("Bus Deleted Successfully!!");
				}
				break;
				
			case 3:
				System.out.print("Enter Bus id:");
				bId = Integer.parseInt(s.nextLine());
				for (i = 0; i < bus.size(); i++) {
					if (bus.get(i).updateBus(bId) == true) {
						found = true;
						break;
					}
				}
				if (checkBusNotFound(found) == true) 
					System.out.println("Bus Updated Successfully!!");
					break;
					
				case 4:
					String src, dest;
					System.out.print("Enter source:");
					src = s.nextLine();
					System.out.print("Enter destination:");
					dest = s.nextLine();
					for (i = 0; i < bus.size(); i++)
						if (bus.get(i).searchBus(src, dest) == true)
							found = true;
					checkBusNotFound(found);
					break;

				case 5:
					if (bus.isEmpty() == true) {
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
