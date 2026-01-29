/*
 *	Author:
 *  Date:
 * 	Collaborator(s): 
*/

import java.util.*;

class starter {
	public static void main(String args[]) {
	 int[] arr = new int[20];
        int min = 1;
        int max = 10;
		 System.out.println("----------------------------------------------------\n These are the 20 numbers");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = (int)(Math.random() * (max - min + 1) + min);
            System.out.print(arr[i] + " ");
        }
			System.out.println("");
			System.out.println("----------------------------------------------------");
		
			int goal = (int)(Math.random() * (max - min + 1) + min);
        int duplicate = 0;
		 System.out.println("The random number to look for is: " + goal);
      
        

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == goal) {
                duplicate++;
        		System.out.println("Duplicate found at index " + i);
            }
        }
        System.out.println("Total number of duplicates for " + goal + " is " + duplicate);
        System.out.println("----------------------------------------------------");
       
        System.out.println("Looking for two in a row: ");
        boolean FC = false;
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] == arr[i + 1]) {
                System.out.println("Two in a row found at indexes " + (i + 1) + " and " + i + ". The number is  " + arr[i]);
                FC = true;
            }
        }
         if (!FC) {
            System.out.println("No simular numbers were found");
        }
        System.out.println("----------------------------------------------------");
        
	}
}
