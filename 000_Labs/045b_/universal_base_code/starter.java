/*
 *	Author:  
 *  Date: 
*/

import java.util.*;

class starter {
	public static void main(String args[]) {
		/*
			Create a program that creates a crossword puzzle hiding 1 word given by the user!

			1. Take a word from the user
			2. Create a 2D String array with a size of 5 larger than the word size in both directions
			3. Choose what direction the word should hide in
				- Vertical, Horizontal, Diagonal
				- EXTRA: Choose if the word should hide forward or backwards
			4. For each letter in the word, hide it into a spot in the 2D array
				- This spot should be chosen randomly within the bounds of the 2D array
			5. Once the word is stored in the array, fill up the rest of the array
				- Note what value is stored in the String array and replacing non-filled values with random letters
				- Given the letters array, choose a random letter to populate it with
			6. Print out the crossword puzzle!
			7. Ask a friend to find the word!
		*/
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a word to hide: ");
        String word = sc.nextLine().toLowerCase();
        int wordLength = word.length();
        int size = wordLength + 5; 

        String[][] grid = new String[size][size];
        int direction = (int)(Math.random() * 3);

        int startRow = 0;
        int startCol = 0;
		 if (direction == 0) { 
            startRow = (int)(Math.random() * size);
            startCol = (int)(Math.random() * (size - wordLength + 1));
            for (int i = 0; i < wordLength; i++) {
                grid[startRow][startCol + i] = String.valueOf(word.charAt(i));
            }
        } 
        else if (direction == 1) { 
            startRow = (int)(Math.random() * (size - wordLength + 1));
            startCol = (int)(Math.random() * size);
            for (int i = 0; i < wordLength; i++) {
                grid[startRow + i][startCol] = String.valueOf(word.charAt(i));
            }
        }
        else { 
            startRow = (int)(Math.random() * (size - wordLength + 1));
            startCol = (int)(Math.random() * (size - wordLength + 1));
            for (int i = 0; i < wordLength; i++) {
                grid[startRow + i][startCol + i] = String.valueOf(word.charAt(i));
            }
        }
         String[] letters = {
            "a","b","c","d","e","f","g","h","i","j",
            "k","l","m","n","o","p","q","r","s","t",
            "u","v","w","x","y","z"
        };

        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                if (grid[r][c] == null) {
                    int randIndex = (int)(Math.random() * letters.length);
                    grid[r][c] = letters[randIndex];
                }
            }
        }
	
	for (int r = 0; r < size; r++) {
    	for (int c = 0; c < size; c++) {
    	 System.out.print(grid[r][c] + " ");
	  }
	 System.out.println();
}
}
}

		
	

