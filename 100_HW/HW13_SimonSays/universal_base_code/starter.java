/*
 *	Author:
 *  Date:
 * 	Collaborator(s): 
*/

import java.util.*;
import pkg.*;

class starter {
	public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Please enter a difficulty level: 1, 2, or 3");
        int diff = sc.nextInt();
        sc.nextLine();

        if(diff == 1){
            playDiff1(sc);
        }
        else if(diff == 2){
            playDiff2(sc);
        }
        else if(diff == 3){
            playDiff3(sc);
        }
        else {
            System.out.println("Wrong number, try again.");
        }
    }

    public static void playDiff1(Scanner sc){
        int round = 1;

        while(true){
            System.out.println("--------------------------------------");
            System.out.println("ROUND " + round);

            String[] sequence = new String[round];

            for(int i = 0; i < round; i++){
                sequence[i] = getColorWord();
                System.out.println(sequence[i]);
            }

            System.out.println("--------------------------------------");
            System.out.println("Memorize the words above!");
            delay(5);

            for(int i = 0; i < 40; i++) System.out.println();

            System.out.println("Please enter the words in the same order:");

            String[] guesses = new String[round];
            boolean wrong = false;

            for(int i = 0; i < round; i++){
                guesses[i] = sc.nextLine();

                if(!guesses[i].equalsIgnoreCase(sequence[i])){
                    wrong = true;
                }
            }

            if(wrong){
                System.out.println("Incorrect! The correct sequence was:");
                printArray(sequence);
                break;
            }
            else{
                System.out.println("Correct! Moving to the next round!");
                round++;
            }
        }
    }

    public static void playDiff2(Scanner sc){
        Random rand = new Random();
        int round = 1;

        while(true){
            System.out.println("--------------------------------------");
            System.out.println("ROUND " + round);

            String[] words = new String[round];
            String[] textColors = new String[round];
            int[] checkMode = new int[round];

            for(int i = 0; i < round; i++){
                words[i] = getColorWord();
                textColors[i] = "BRIGHT_" + getColorWord();
                checkMode[i] = rand.nextInt(2);

                Colors.println(words[i], textColors[i]);
            }

            System.out.println("--------------------------------------");
            System.out.println("Memorize the sequence above!");
            delay(5);

            for(int i = 0; i < 40; i++) System.out.println();

            System.out.println("Now repeat the sequence.");

            String[] guesses = new String[round];
            boolean wrong = false;

            for(int i = 0; i < round; i++){
                if(checkMode[i] == 0){
                    System.out.println("Enter the WORD for position " + (i+1));
                } else {
                    System.out.println("Enter the TEXT COLOR for position " + (i+1));
                }

                guesses[i] = sc.nextLine();

                if(checkMode[i] == 0){
                    if(!guesses[i].equalsIgnoreCase(words[i])) wrong = true;
                }
                else {
                    if(!guesses[i].equalsIgnoreCase(textColors[i].replace("BRIGHT_", ""))) wrong = true;
                }
            }

            if(wrong){
                System.out.println("Incorrect! The correct sequence was:");
                for(int i = 0; i < round; i++){
                    System.out.println(words[i] + " / " + textColors[i].replace("BRIGHT_", ""));
                }
                break;
            }
            else{
                System.out.println("Correct! Next round!");
                round++;
            }
        }
    }

    public static void playDiff3(Scanner sc){
        Random rand = new Random();
        int round = 1;

        while(true){
            System.out.println("--------------------------------------");
            System.out.println("ROUND " + round);

            String[] words = new String[round];
            String[] textColors = new String[round];
            String[] bgColors = new String[round];
            int[] mode = new int[round];

            for(int i = 0; i < round; i++){
                words[i] = getColorWord();
                textColors[i] = "BRIGHT_" + getColorWord();
                bgColors[i] = "BG_" + getColorWord();

                mode[i] = rand.nextInt(3);

                Colors.println(words[i], textColors[i], bgColors[i]);
            }

            System.out.println("--------------------------------------");
            System.out.println("Memorize the sequence above!");
            delay(5);

            for(int i = 0; i < 40; i++) System.out.println();

            System.out.println("Repeat the sequence.");

            String[] guesses = new String[round];
            boolean wrong = false;

            for(int i = 0; i < round; i++){
                if(mode[i] == 0){
                    System.out.println("Enter the WORD for position " + (i+1));
                }
                else if(mode[i] == 1){
                    System.out.println("Enter the TEXT COLOR for position " + (i+1));
                }
                else {
                    System.out.println("Enter the BACKGROUND COLOR for position " + (i+1));
                }

                guesses[i] = sc.nextLine();

                if(mode[i] == 0){
                    if(!guesses[i].equalsIgnoreCase(words[i])) wrong = true;
                }
                else if(mode[i] == 1){
                    if(!guesses[i].equalsIgnoreCase(textColors[i].replace("BRIGHT_", ""))) wrong = true;
                }
                else {
                    if(!guesses[i].equalsIgnoreCase(bgColors[i].replace("BG_", ""))) wrong = true;
                }
            }

            if(wrong){
                System.out.println("Incorrect!");
                for(int i = 0; i < round; i++){
                    System.out.println(words[i] + " / " +
                        textColors[i].replace("BRIGHT_", "") +
                        " / " +
                        bgColors[i].replace("BG_", ""));
                }
                break;
            }
            else{
                System.out.println("Correct! Next round!");
                round++;
            }
        }
    }

    public static void printArray(String[] arr){
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static String getColorWord(){
        int rand = (int)(Math.random()*5);
        switch (rand){
            case 0: return "Purple";
            case 1: return "Red";
            case 2: return "Green";
            case 3: return "Yellow";
            case 4: return "Blue";
            default: return "White";
        }
    }

    public static void delay(int count){
        for (int i = 0; i < count; i++) {
            System.out.print(count-i);
            try{
                Thread.sleep(1000);
            }
            catch(InterruptedException e){
                e.printStackTrace();
            }
        }
    }
}
