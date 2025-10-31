import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

class MenuItem {
	String name;
	double price;

	public MenuItem(String name,double price) {
		this.name=name;
		this.price=price;
	}

}

public class RestaurantBillingSystem {
	public static void main(String [] args) {
		Scanner cin=new Scanner(System.in);
		RestaurantOperations system = new RestaurantOperations();

		int choice;
		do {
			System.out.println("\n=== Java Restaurant Billing System (CUI) ===");
			System.out.println("1. Show Menu");
			System.out.println("2. Add Menu Item");
			System.out.println("3. Remove Menu Item");
			System.out.println("4. Take Order");
			System.out.println("5. Exit");
			System.out.print("Enter your choice: ");
			choice = cin.nextInt();

			switch(choice) {
			case 1:
				system.showMenu();
				break;
			case 2:
				system.addMenuItem();
				break;
			case 3:
				system.removeMenuItem();
				break;
			case 4:
				system.takeOrder();
				double finalBill=system.calculateBill();
				system.printReceipt(finalBill);
				break;
			case 5:
				System.out.println("Exiting... Thank you for visiting!");
				break;
			default:
				System.out.println("Invalid choice! Try again.");
			}
		} while (choice != 5);

	}
}

class RestaurantOperations {
	private ArrayList<MenuItem> foodMenu = new ArrayList<>();
	private Scanner cin = new Scanner(System.in);
	private double total = 0;

	// Constructor b initializes default menu
	public RestaurantOperations() {
		foodMenu.add(new MenuItem("Burger", 250));
		foodMenu.add(new MenuItem("Pizza", 300));
		foodMenu.add(new MenuItem("Fries", 100));
		foodMenu.add(new MenuItem("Cold Drink", 120));
	}

	//Method: Show Menu
	public void showMenu() {
		System.out.println("\n=== Food Menu ===");
		for(int i=0; i<foodMenu.size(); i++) {
			System.out.println((i + 1) + ". " + foodMenu.get(i).name +
			                   " - Rs. " + foodMenu.get(i).price);
		}
	}

	//Method: Add Menu Item
	public void addMenuItem() {
		System.out.print("\nEnter new item name: ");
		//cin.nextLine();
		String name=cin.nextLine();
		System.out.print("Enter price of "+name+": ");
		double price=cin.nextDouble();

		foodMenu.add(new MenuItem(name,price));
		System.out.println(name+" added successfully!");
	}

	//Method: Remove Menu Item
	public void removeMenuItem() {
		showMenu();
		System.out.print("\nEnter item number to remove: ");
		int index=cin.nextInt();
		if(index>=1 && index<=foodMenu.size()) {
			String removedName=foodMenu.get(index-1).name;
			foodMenu.remove(index-1);
			System.out.println(removedName+" removed successfully!");
		} else {
			System.out.println("Invalid item number!");
		}
	}

	//Method: Take Order
	public void takeOrder() {
		showMenu();
		System.out.print("\nHow many item do u want to order? ");
		int n=cin.nextInt();
		for(int i=0; i<n; i++) {
			System.out.print("Enter item number: ");
			int itemNo=cin.nextInt();
			if(itemNo<1 || itemNo>foodMenu.size()) {
				System.out.println("Invalid item number! Try again.");
				i--;  //repeat iteration
				continue;
			}
			System.out.print("Enter quantity: ");
			int qty=cin.nextInt();

			MenuItem select=foodMenu.get(itemNo-1);
			double cost=select.price * qty;
			total += cost;
			System.out.println("Added: " + select.name + " x " + qty + " = Rs. " + cost);
		}
	}

	//Method: Calculate Bill
	public double calculateBill() {
		double gst=total * 0.05;  //5%
		double finalBill=total + gst;
		System.out.println("\nGST (5%) = Rs. "+gst);
		return finalBill;
	}

	//Method: Print Receipt + Save to File
	public void printReceipt(double finalBill) {
		System.out.println("\n===== Final Bill =====");
		System.out.println("Total (without GST): Rs. " + total);
		System.out.println("Amount Payable (with GST): Rs. " + finalBill);
		System.out.println("\nThank you for visiting!");
		try {
			// Create FileWriter to write data into a file
			FileWriter writer = new FileWriter("bill.txt", true);

			writer.write("===== Final Bill =====\n");
			writer.write("Total (without GST): Rs. " + total + "\n");
			writer.write("Amount Payable (with GST): Rs. " + finalBill + "\n");
			writer.write("Thank you for visiting!\n");
			writer.write("=======================\n\n");

			writer.close();
			System.out.println("\n(Bill has been saved to bill.txt)");
		} catch (IOException e) {
			System.out.println("An error occurred while saving the bill.");
		}

		total = 0;
	}

}
