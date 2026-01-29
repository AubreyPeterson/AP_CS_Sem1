/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
	 int num = (int)(Math.random()*(1000-1)+1);
	Scanner sc = new Scanner(System.in);
	 System.out.println("This is a guessing game, guess a number between 1 and 1000 and I will tell you if the answer is higher or lower from your guess.\n whats you guess?");
	int guess = sc.nextInt();
	while(guess != num) {
		if (guess>num) { 
			System.out.println("Lower, guess again");
			guess = sc.nextInt();
	}
		else if(guess<num) {
			System.out.println("Higher, guess again");
			guess = sc.nextInt();

		}
		else { 
			break;
	}
}
System.out.println("You got it!");
}
}
