/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter you Name: ");
	String a = sc.nextLine();
	getlastname(a);
	
		
	}
	
	public static void getlastname(String a){
		String name = a;
		
		int i = name.indexOf(" ");
		System.out.println("The Last name is:" + name.substring(i + 1) + ". ");
	}
}
