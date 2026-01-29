/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
	System.out.println("Choose between a Duck, Soda, or Face to be drawn using keyboard buttons.");
	Scanner sc = new Scanner(System.in);
	String test = sc.nextLine();
		if(test.equals("Duck")) {
		System.out.println("you have choosen duck");
		                                                     
  System.out.println("                               XXXXXXX           ");   
  System.out.println("                             XX       XX         ");      
  System.out.println("                             X       X   XXX     ");       
  System.out.println("                             X       X   X XXXX  ");       
  System.out.println("                             X           XX  ");   
  System.out.println("           XXXXXXXXXXXXXXXXXXXXXXX     XXX         ");     
  System.out.println("      XXXXXXX               XXXXXXXXXXXX            ");    
  System.out.println("     XXX                          XX     XXX        ");     
  System.out.println("    X                               X       X        ");    
  System.out.println("   X XX                           XX         X       ");    
  System.out.println("    X  XXXXX                 XXXXX          X       ");     
  System.out.println("     XXX    XXXXXXXXXXXXXXXXX            XXX         ");    
  System.out.println("        XXXXXX                     XXXXXX           ");     
  System.out.println("             XXXXXXXXXXXXXXXXXXXXX                  ");    
                                                    
		}
		else if(test.equals("Soda")) {
			System.out.println("you have choosen Soda");
			System.out.println(" ________________________");
			System.out.println("|                        |");
			System.out.println("|                        |");
			System.out.println("|                        |");
			System.out.println("|     _   _   _  _       |");
			System.out.println("|    |_  | | | 1|_|      |");
			System.out.println("|     _| |_| |_1| |      |");
			System.out.println("|                        |");
			System.out.println("|                        |");
			System.out.println("|                        |");
			System.out.println("|                        |");
			System.out.println("|                        |");
			System.out.println("|                        |");
			System.out.println("|                        |");
			System.out.println("|                        |");
			System.out.println("|                        |");
			System.out.println("|________________________|");
		}
		else if(test.equals("Face")) {
			System.out.println("You have choosen Face");
			System.out.println("...........:++++++++++++****######%##%##..........");
			System.out.println("..........:+++++++++++++**#####%%%%%%%%##.........");
			System.out.println("..........=++=++++++++++**###%%%%%%%%%%%%=........");
			System.out.println(".........======++++++++*###*###%%%#%%%%%%%........");
			System.out.println("........:+=======++++**#%%%%%##%%%%%%%%%%%-.......");
			System.out.println("....:*+*#+===========+**####%%%%%%%%###%%%=.......");
			System.out.println("....+#=+++======+===*#%%#%%@%##%%%%%%%%%%%-.......");
			System.out.println("....+++*========+++#%%#+@@@@@@@%%@%#@@%%@%:.......");
			System.out.println("....-%@#+=======++*###=*%@%%@@@%***%@@@@@@:.......");
			System.out.println("....:=**=======++******##%@@@@%*++#@@@@@@+........");
			System.out.println("....:===========+*######%%%%#**+++*%@@@@@.........");
			System.out.println(".....:==*=======+##########****+++*#@@@@:.........");
			System.out.println("......-+=======+*##########*++===+*#%@@%:.........");
			System.out.println("......==+======+*####*#*###*=+*+=+*#%@@%..........");
			System.out.println("......==++=====++****+++**#+=+++++*##@@:..........");
			System.out.println("......==++=====+++=+++==+*#*#@@%*#%@@@:...........");
			System.out.println(".....:==++=====++==+===++*##%%#%@@@%%.............");
			System.out.println("....:+==++=====+====-==+**#%%%%@@@@@=.............");
			System.out.println("...-++=++++===+==--=+*#%%%%%@@@@@@@%..............");
			System.out.println(".:=+===++++++=+====*###*#%%%@@@@@@%*..............");
			System.out.println("++++==+++***+++===+##*+*#%%%@@@@@@%#%+-...........");
			System.out.println("++*+==+++*****#*+++*##*###%%@@@@@@@%%#%%*:........");
			System.out.println("*#*+++++++**###***+++****#%%%@@@@@@@##%%%%%*:.....");
	}
	
	else {
		System.out.println("Your input was not recognized, please choose one of the choices provided.");
	}
}
}
