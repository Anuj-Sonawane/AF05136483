package myCode;

import java.util.Scanner;

public class WAPcase
{
	Scanner scanner = new Scanner(System.in);
	
	//First Program
	public int square()
	{
		System.out.println("Enter a number: ");
		int a = scanner.nextInt();
		
		if(a%2==0) {
			int square = a*a;
			System.out.println(square);			
		}
		return a;
	}
	
	//Second Program
	public int check() {
		System.out.print("Enter a number:");
		int b = scanner.nextInt();
		if(b>=0) {
			int cube = b*b*b;
			System.out.println(cube);
		}
		else {
			System.out.println(b*b);
		}
		return b;
	}
	
	//Third Program
	public void check2() {
		System.out.print("Enter a number:");
		int c = scanner.nextInt();
		
		if(c>0) {
			System.out.println("Positive!");
		}
		else if (c==0) {
			System.out.println("Zero!");
		}
		else {
			System.out.println("Negative!");
		}
	}
	
	//Fourth Program
	public void grade() {
		int total = 0;
		int marks[] = new int[5];
		for(int i=0;i<marks.length;i++) {
			System.out.println("Enter marks:");
			marks[i] = scanner.nextInt();
		}
		for(int i=0;i<marks.length;i++) {
			total += marks[i];
		}
		int grade = total/5;
		Character grd;
		
		//Using Switch Case
		switch ((int) grade/10) {
		case 9: {
			System.out.println("Grade A");
			break;
		}
		case 8: {
			System.out.println("Grade B");
			break;
		}
		case 7: {
			System.out.println("Grade C");
			break;
		}
		case 6: {
			System.out.println("Grade D");
			break;
		}
		case 5: {
			System.out.println("Grade E");
			break;
		}
		default:
			System.out.println("FAIL");
		}
		
		//Using If-Else Ladder
//		if(grade>80) {
//			grd = 'A';
//		}
//		else if (grade>70) {
//			grd = 'B';
//		}
//		else if (grade>60) {
//			grd = 'C';
//		}
//		else if (grade>50) {
//			grd = 'D';
//		}
//		else if (grade>40) {
//			grd = 'E';
//		}
//		else {
//			grd  = 'F';
//		}
		System.out.println("Your total is: "+ total);
		System.out.println("Your average is: "+ grade);
//		System.out.println("Your grad is: "+ grd);
	}
	
	//Fifth Program
	public void roi() {
		int age = 0;
		double roi = 0;
		Character gender;
		
		System.out.print("Enter your Age: ");
		age = scanner.nextInt();
		
		System.out.print("Enter your Gender(M/F): ");
		gender = scanner.next().charAt(0);
		
		if(age>=60) {
			if(gender =='M') {
				roi = 9;
			}
			else {
				roi = 9.5;
			}
		}
		else {
			roi = 5;
		}
		System.out.println("Your Age is: "+age+" and your ROI: "+roi+"%.");
	}
	//Main Function
	public static void main(String args[]) {
		WAPcase wap = new WAPcase();
//		wap.square();
//		wap.check();
//		wap.check2();
//		wap.grade();
		wap.roi();
		
	}
}
