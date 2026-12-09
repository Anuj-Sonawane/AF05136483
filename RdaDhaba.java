package myCode;

import java.util.Scanner;

public class RdaDhaba {
	Scanner scanner = new Scanner(System.in);
	int total = 0;
	String order ="";
	Character ask;
	public void order() {
		do {
		System.out.println("What would you like to do?");
		System.out.println("1. Order Starters.");
		System.out.println("2. Order Main Course.");
		System.out.println("3. Order Breads.");
		System.out.println("4. Order Rice.");
		System.out.println("5. Order Desserts.");
		System.out.println("6. Bill.");
		System.out.println("7. Exit.");
		int sr = scanner.nextInt();
		
		switch (sr) {
		case 1: {
			System.out.println("Choose Starter");
			System.out.println("1. Paneer Chilly........200/-");
			System.out.println("2. Veg. Manchurian........180/-");
			System.out.println("3. Mushroom Tikka........200/-");
			int op1 = scanner.nextInt();
			switch (op1) {
			case 1: {
				int qty = 1;
				System.out.println("How many?");
				qty = scanner.nextInt();
				total += 200*qty;
				order += "Paneer Chilly "+"x"+qty+"\n";
				break;
			}
			case 2: {
				int qty = 1;
				System.out.println("How many?");
				qty = scanner.nextInt();
				total += 180*qty;
				order += "Veg.Manchurian "+"x"+qty+"\n";
				break;
			}
			case 3: {
				int qty = 1;
				System.out.println("How many?");
				qty = scanner.nextInt();
				total += 200*qty;
				order += "Mushroom Tikka "+"x"+qty+"\n";
				break;
			}
			}
			break;
			}
		case 2: {
			System.out.println("Choose Main Course");
			System.out.println("1. Veg.Kolhapuri........210/-");
			System.out.println("2. Paneer Tikka Masala........230/-");
			System.out.println("3. Mushroom Kadai........230/-");
			int op2 = scanner.nextInt();
			switch (op2) {
			case 1: {
				int qty = 1;
				System.out.println("How many?");
				qty = scanner.nextInt();
				total += 210*qty;
				order += "Veg.Kolhapuri "+"x"+qty+"\n";
				break;
			}
			case 2: {
				int qty = 1;
				System.out.println("How many?");
				qty = scanner.nextInt();
				total += 230*qty;
				order += "Paneer Tikka Masala "+"x"+qty+"\n";
				break;
			}
			case 3: {
				int qty = 1;
				System.out.println("How many?");
				qty = scanner.nextInt();
				total += 230*qty;
				order += "Mushroom Kadai "+"x"+qty+"\n";
				break;
			}
			}
			break;
			}
		case 3: {
			System.out.println("Choose Breads");
			System.out.println("1. Chapati........20/-");
			System.out.println("2. Butter Roti........35/-");
			System.out.println("3. Butter Naan........45/-");
			int op3 = scanner.nextInt();
			switch (op3) {
			case 1: {
				int qty = 1;
				System.out.println("How many?");
				qty = scanner.nextInt();
				total += 20*qty;
				order += "Chapati "+"x"+qty+"\n";
				break;
			}
			case 2: {
				int qty = 1;
				System.out.println("How many?");
				qty = scanner.nextInt();
				total += 35*qty;
				order += "Butter Roti "+"x"+qty+"\n";
				break;
			}
			case 3: {
				int qty = 1;
				System.out.println("How many?");
				qty = scanner.nextInt();
				total += 45*qty;
				order += "Butter Naan "+"x"+qty+"\n";
				break;
			}
			}
			break;
			}
		case 4: {
			System.out.println("Choose Rice");
			System.out.println("1. Paneer Biryani........210/-");
			System.out.println("2. Dal Khichdi........180/-");
			System.out.println("3. Jeera Rice........170/-");
			int op4 = scanner.nextInt();
			switch (op4) {
			case 1: {
				int qty = 1;
				System.out.println("How many?");
				qty = scanner.nextInt();
				total += 210*qty;
				order += "Paneer Biryani "+"x"+qty+"\n";
				break;
			}
			case 2: {
				int qty = 1;
				System.out.println("How many?");
				qty = scanner.nextInt();
				total += 180*qty;
				order += "Dal Khichdi "+"x"+qty+"\n";
				break;
			}
			case 3: {
				int qty = 1;
				System.out.println("How many?");
				qty = scanner.nextInt();
				total += 170*qty;
				order += "Jeera Rice "+"x"+qty+"\n";
				break;
			}
			}
			break;
			}
		case 5: {
			System.out.println("Choose Desserts");
			System.out.println("1. Ice-Cream Brownie........130/-");
			System.out.println("2. Royal Falooda........140/-");
			System.out.println("3. Gulab Jamun........120/-");
			int op5 = scanner.nextInt();
			switch (op5) {
			case 1: {
				int qty = 1;
				System.out.println("How many?");
				qty = scanner.nextInt();
				total += 130*qty;
				order += "Ice-Cream Brownie "+"x"+qty+"\n";
				break;
			}
			case 2: {
				int qty = 1;
				System.out.println("How many?");
				qty = scanner.nextInt();
				total += 140*qty;
				order += "Royal Falooda "+"x"+qty+"\n";
				break;
			}
			case 3: {
				int qty = 1;
				System.out.println("How many?");
				qty = scanner.nextInt();
				total += 120*qty;
				order += "Gulab Jamun "+"x"+qty+"\n";
				break;
			}
			}
			break;
			}
		case 6: {
			System.out.println("Your ordered items are:");
			System.out.println(order);
			System.out.print("Your total bill is: " + total +"/-");
			break;
		}
		case 7: {
			break;
		}
		default:
			System.out.println("Choose an option.");;
		}
		System.out.println("Anything Else?(Y/N)");
		ask = scanner.next().charAt(0);
		}
		while (ask == 'Y');
		System.out.println("Thanks for Visiting!!!");
		System.out.println("You ordered:");
		System.out.println(order);
		System.out.println("Your total bill is: " + total +"/-");
	}
	public static void main(String args[]) {
		System.out.println("Welcome to R da Dhaba!!!");
		RdaDhaba rda = new RdaDhaba();
		rda.order();
	}
}
