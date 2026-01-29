/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
System.out.println("Enter a number greater than 5:");
        Scanner sc = new Scanner(System.in);
        int num1 = sc.nextInt();
        int num2 = 5;
        
        if (num1 > num2) {
            System.out.print("That's correct!!"); 
        }
        else{
        	System.out.print("sorry thats incorrect");
        }
    }
	}
