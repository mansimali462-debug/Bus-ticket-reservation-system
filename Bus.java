package booking;
import java.util.*;
public class Bus extends PassengerDetails{
	int busId;
	String source;
	String destination;
	double price;
	int hour, minute, h, m;
	boolean booked = false;
	int seats = 40;
	Scanner s = new Scanner(System.in);
	public void checkTimeFormat(int h, int m) {
		if (h>=0&&h < 24 && m>=0&&m < 60) {
			hour = h;
			minute = m;
		} else {
			System.out.println("Wrong time format!!");
		}
	}
	public void inputBusDetails() {
		System.out.print("Enter Bus Id:");
		busId = Integer.parseInt(s.nextLine());
		System.out.print("Enter Source:");
		source = s.nextLine();
		System.out.print("Enter Destination:");
		destination = s.nextLine();
		System.out.print("Enter Price:");
		price = Double.parseDouble(s.nextLine());
		System.out.println("Enter Time in 24 hour format:");
		System.out.print("Enter Hours:");
		h = Integer.parseInt(s.nextLine());
		System.out.print("Enter Minutes:");
		m = Integer.parseInt(s.nextLine());
		checkTimeFormat(h, m);
	}
	public void displayBus() {
		System.out.println("--------------------------------------------------------------");
		System.out.println("                          " + "Bus Details");
		System.out.println("--------------------------------------------------------------");
		System.out.println("    " + "Bus_id:" + busId);
		System.out.println("    " + "Source:" + source + "         " + "Destination:" + destination);
		System.out.println("    " + "Price:" + price + "        " + "Time:" + hour + ":" + minute + "         " + "Seat Avaliable:" + seats);
		System.out.println("--------------------------------------------------------------");
	}
	
	public boolean searchBus(String src, String dest) {
		boolean busFound = false;
		if (source.equalsIgnoreCase(src) && destination.equalsIgnoreCase(dest)) {
			displayBus();
			busFound = true;
		}
		return busFound;
	}
	public boolean deleteBus(int bId) {
		boolean busFound = false;
		if (bId == busId) {
			busFound = true;
		}
		return busFound;
	}
	public boolean updateBus(int bId) {
		boolean busFound = false;
		if (bId == busId) {
			inputBusDetails();
			busFound = true;
		}
		return busFound;
	}
	public void displayAll() {
		displayBus();
	}
	public void insertBus() {
		inputBusDetails();
	}

}

