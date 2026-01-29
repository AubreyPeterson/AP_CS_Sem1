import java.util.*;
import java.io.*;

class starter {
	public static void main(String args[]) throws Exception {
        File text = new File("./passwords.txt");	
        Scanner numLines = new Scanner(text);		
        Scanner sc = new Scanner(text);				
     
		int count = 0; 
        while(numLines.hasNextLine()){		
			numLines.nextLine();
            count++;
        }  
		
		String [] passwords = new String[count];		
		int i = 0;
        while(sc.hasNextLine()){
            String line = sc.nextLine();
            passwords[i] = line;
			i++;
        }  

int lvl1 = 0;
int lvl2 = 0;
int lvl3 = 0;
String symbols = "!@#$%^&*";

for (int j = 0; j < passwords.length; j++) {
    String pwd = passwords[j];

    boolean hasLength = pwd.length() >= 8;
    boolean hasSymbol = false;
    for (int k = 0; k < symbols.length(); k++) {
        if (pwd.contains("" + symbols.charAt(k))) {
            hasSymbol = true;
            break;
        }
    }

    if (hasLength && hasSymbol) {
        lvl3++;
    } else if (hasLength) {
        lvl1++;
    } else if (hasSymbol) {
        lvl2++;
    }
}
System.out.println("Passwords with 8 or more characters: " + lvl1);
System.out.println("Passwords with a symbol: " + lvl2);
System.out.println("Passwords with both length and symbol: " + lvl3);
	}
}
