/*
 *	Author:
 *  Date:
 * 	Collaborator(s): 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
	Scanner sc = new Scanner(System.in);
		int money = 100;

		System.out.println("	Slot Machine Rules:\n 1. Each player starts with $100.\n 2. Input a wager less than your total amount of money.\n 3. The slot machine will roll 3 numbers from 1 to 10.\n a. If two numbers match, you double your money.\n b. If three numbers match, you triple your money.\n c. If none match, you lose your money.\n --------------------------------------------------");

		String yesNo = "y";

		while (yesNo.equals("Yes") || yesNo.equals("yes") || yesNo.equals("Y") || yesNo.equals("y")) {
			if (money <= 0) {
				System.out.println("\nYou have run out of money. Game over!");
				break;
			}

		
			System.out.println("\nWould you like to play the slots? (Yes/yes/Y/y) : ");
			yesNo = sc.nextLine();

			
			if (!(yesNo.equals("Yes") || yesNo.equals("yes") || yesNo.equals("Y") || yesNo.equals("y"))) {
				break;
			}

			System.out.println("You have $" + money + ". How much would you like to wager?");
			int wager = sc.nextInt();
			sc.nextLine(); 

			if (wager > money || wager <= 0) {
				System.out.println("Invalid wager. Please enter a wager less than or equal to your total money.");
				continue;
			}

			System.out.println("Great! Let's play!!!\n Your rolls are:");
			int num1 = (int)(Math.random() * 10 + 1);
			int num2 = (int)(Math.random() * 10 + 1);
			int num3 = (int)(Math.random() * 10 + 1);
			System.out.println("________\n|" + num1 + "|" + num2 + "|" + num3 + "|");

		
			if (num1 == num2 && num2 == num3) {
				money += wager * 3;
				System.out.println("Triple match! You tripled your money! You now have $" + money);
			} else if (num1 == num2 || num1 == num3 || num2 == num3) {
				money += wager * 2;
				System.out.println("Double match! You doubled your money! You now have $" + money);
			} else {
				money -= wager;
				System.out.println("No match. Better luck next time! You now have $" + money);
			}
		}

		System.out.println("\nSorry game over, have a great day!");
		sc.close();
	}
}
