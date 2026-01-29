/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter 2 numbers to create a range for your random number");
		System.out.print("Please enter an integer:");
		int num1 = sc.nextInt();
		System.out.print("Please enter another integer (bigger than the first):");
		int num2 = sc.nextInt();
		boolean condition1;
			 condition1 = (num1<num2);
		if(condition1) {
			boolean condition2;
			 condition2 = (num1 == 0);
				if(condition2){
			System.out.println("Your range is " + num1 + " to " + num2 + ".");
			System.out.println("Here are 5 numbers generated in that range:");
			int Math1 = (int)(Math.random()*num2 +num1);
			int Math2 = (int)(Math.random()*num2 +num1);
			int Math3 = (int)(Math.random()*num2 +num1);
			int Math4 = (int)(Math.random()*num2 +num1);
			int Math5 = (int)(Math.random()*num2 +num1);
			System.out.print(Math1+", "+Math2+", "+Math3+", "+Math4+", "+Math5);
			
						
			}
			boolean condition3;
		condition3 = (num1 != 0);
					if(condition3) {
					int Diff = num2 - num1;
					System.out.println("Your range is " + num1 + " to " + num2 + ".");
					System.out.println("Here are 5 numbers generated in that range:");
					int notzero1 = (int)(Math.random()*Diff + num1);
					int notzero2 = (int)(Math.random()*Diff + num1);
					int notzero3 = (int)(Math.random()*Diff + num1);
					int notzero4 = (int)(Math.random()*Diff + num1);
					int notzero5 = (int)(Math.random()*Diff + num1);
					System.out.print(notzero1+", "+notzero2+", "+notzero3+", "+notzero4+", "+notzero5);
				}
					}
}
}
