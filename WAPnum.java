package myCode;

import java.util.Scanner;

public class WAPnum {
	public void minmax() {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter first number:");
		int num1 = scanner.nextInt();
		
		System.out.println("Enter second number:");
		int num2 = scanner.nextInt();
		System.out.println();
		if(num1>num2) {
			for(int i= num2; i<=num1;i++) {
				System.out.println(i);
			}
		}
		else {
			for(int i= num2; i>=num1;i--) {
				System.out.println(i);
			}
		}
	}
	
	public static void main(String args[]) {
		WAPnum wap = new WAPnum();
		wap.minmax();
	}
}
