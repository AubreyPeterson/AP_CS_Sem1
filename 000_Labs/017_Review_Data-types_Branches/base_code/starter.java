/*
 *	Author:  Aubrey
 *  Date: 
*/

import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("This is a Game of Dungeons and Dragons");
		System.out.print("name you character: ");
		String name = sc.nextLine();
		System.out.println("Your Character name is " + name);
		System.out.println("Now, Choose you character starting class: Wizard, Dwarf, or Knight.");
		String title = sc.nextLine();
		if((title.equals("Wizard"))||(title.equals("wizard"))) {
			System.out.println("You Have Choosen Wizard.");
			
		}
			else if((title.equals("Dwarf"))||(title.equals("dwarf"))) {
				System.out.println("You Have Choosen Dwarf.");
			}
				else if((title.equals("Knight"))||(title.equals("knight"))) {
					System.out.println("You Have Choosen Knight.");
				}
					else {
						System.out.println("Class not recognized, please choose a class from the ones provided,");
						 title = sc.nextLine();
						
						if((title.equals("Wizard"))||(title.equals("wizard"))) {
							System.out.println("You Have Choosen Wizard.");
						}
							else if((title.equals("Dwarf"))||(title.equals("dwarf"))) {
								System.out.println("You Have Choosen Dwarf.");
							}
									else if((title.equals("Knight"))||(title.equals("knight"))) {
										System.out.println("You Have Choosen Knight.");
									}
					}				
									System.out.println("You have 20 attribute points to spend for the following catagories; Vigor, Intelligence, Charisma, and Strength:");
									int points = 20;
									System.out.print("Vigor 1-10:   ");
									int Vigor = sc.nextInt();
									if((Vigor>0) && (Vigor<=10)) {
										System.out.println("your Vigor level is now " + Vigor + ". You now have a remainder of " + (20-Vigor) + " points." );
										int remainder = 20-Vigor;
										System.out.println("Intelligence 1-10:");
									int Intel = sc.nextInt();
									if((Intel>0) && (Intel<=10) && (Intel<= remainder)) {
										System.out.println("your Intelligence level is now " + Intel + ". You now have a remainder of " + (remainder-Intel) + " points.");
										remainder = remainder-Intel;
										System.out.println("Charisma 1-10:");
										int Charm = sc.nextInt();
									if((Charm>0) && (Charm<=10) && (Charm<=remainder)) {
										System.out.println("your Charisma level is now " + Charm + ". You have a remainder of " + (remainder-Charm) + " points.");
										remainder = remainder-Charm;
									System.out.println("Strength 1-10:");
										int Strength = sc.nextInt();
									if((Strength>0) && (Strength<=10) && (Strength<=remainder)) {
										System.out.println("your Strength level is now " + Strength + ". You have a remainder of " + (remainder-Strength) + " points.");
										System.out.println("Here are you final results:");
										System.out.println("_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-");
										System.out.println("	⭐		🌟		Your name is: " + name +  "		🌟		");
										System.out.println("					Your Class is: " + title +  "			🌟		");
										System.out.println("		🌟			Strength: " + Strength +  "	   	⭐		");
										System.out.println("				⭐	Charisma: " + Charm  +  "	⭐		⭐		");
										System.out.println("					Intelligence: " + Intel +  "				⭐		");
										System.out.println("	⭐		🌟		Vigor: " + Vigor +  "			 	⭐			");

									}
									}
									
								
				}		
		}
	}

}