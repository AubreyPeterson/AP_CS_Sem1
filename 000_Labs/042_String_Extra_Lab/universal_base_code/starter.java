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
		
		System.out.println("Enter a sentence.");
		String sentence = sc.nextLine();
	String ans = " ";
		
		while(sentence.indexOf(" ") != -1){
				
		int space = sentence.indexOf(" ");
		String word = sentence.substring(0,space);
		sentence = sentence.substring(space + 1);
		ans = word + " " + ans;
		}
	System.out.print(sentence + " " + ans);

		
	}
}
