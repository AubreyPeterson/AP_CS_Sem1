/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
int number = (int)(Math.random()*(1000-1)+1);
System.out.println("Guess a number between 1 and 1000.");
int guess = sc.nextInt();
if(guess == number) {
	System.out.println("thats right!");
}
else if(guess < number) {
	System.out.println("Incorrect, the number I am thinking of is higher. The number was " + number + ".");
}
else if(guess>number) {
	System.out.println("Incorrect, the number I am thinking of is lower. The number was " + number + ".");
}
	}
}
