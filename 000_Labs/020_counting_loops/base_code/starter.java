/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int start = 0;
		System.out.print("Whats your name?");
		String name = sc.nextLine();
		System.out.print("How many times do you want you name to be printed?");
		int number = sc.nextInt();
		while(start < number){
			System.out.println(name);
			start = start + 1;
		}
	}
}