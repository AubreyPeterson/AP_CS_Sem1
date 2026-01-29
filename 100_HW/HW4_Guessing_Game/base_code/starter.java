/*
 *	Author:Aubrey P
 *  Date:
 * 	Collaborator:
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
	Scanner sc = new Scanner(System.in);

String guess;
        String guess_2;
        String guess_3;

        System.out.println("This is a guessing game.");
        
        int a = (int)(Math.random() * 1 + 1);
        
        if (a == 1) {
            System.out.println("I am thinking of a planet in our solar system.");
            System.out.println("What's your guess?");
            guess = sc.nextLine();
            
            if (guess.equals("Earth")) {
                System.out.println("That's Right!");
            } else {
                System.out.println("Sorry, that's wrong, here's another hint,");
                System.out.println("what's the third planet from the sun?");
                guess_2 = sc.nextLine();
                
                if (guess_2.equals("Earth")) {
                    System.out.println("That's Correct!");
                } else {
                    System.out.println("Sorry, that's incorrect, here is you last hint,");
                    System.out.println("we live on this planet, what is the planet?");
                    guess_3 = sc.nextLine();
                    
                    if (guess_3.equals("Earth")) {
                        System.out.println("That's right!");
                    } else {
                        System.out.println("Sorry, that's wrong. The answer was Earth.");
                    }
                }
            }
        }
	}
}
