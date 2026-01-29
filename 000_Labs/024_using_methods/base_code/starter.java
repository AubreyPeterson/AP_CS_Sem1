/*
 *	Author:  Aubrey
 *  Date: 
*/

import java.io.*;
import java.util.*;
import java.time.*;
import java.time.format.*;
import java.util.Scanner;

class starter {
	static long startTime = 0;
	static ArrayList<String> arr = new ArrayList<String>();

	public static void main(String args[]) throws InterruptedException {
		// Write your code here!
			System.out.println("Welcome to Type Quest\n it is currently "+ getTime() + " and we are ready to play!\n Given a sentence, type it as fast as possible!" );
		System.out.println(" \n---------------------------------------------------------------------");
		
		while(true) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Would you like to:\n1 - Play random\n2 - Play set\n3 - Quit");
		int gamemode = sc.nextInt();
		double a;
		int b;
		double c;
		double d;
		double e;
		int f;
		double g;
		double h;
		sc.nextLine();

		if(gamemode == 1) {
			String important = getSentence();
			System.out.println("You've chosen to randomly select a sentence.\n-----------------Your sentence is:-----------------\n" + important + "\n---------------------------------------------------");
		    countdown();
			startTimer();
			String typedwords = sc.nextLine();
			
			System.out.println("Nice job! Here is your result!");
			System.out.println("Time: " +endTimer() );
			System.out.println("Errors:" + compareSentences(important, typedwords) + "/" + lettersInSentence(important));
			
			 a = (double)((lettersInSentence(important)/(endTimer()/60)));
			 b = (int)((lettersInSentence(important)/(endTimer()/60)));
			 c = (int)((a%b)*100);
			 d = (double)(b + (c/100));
			 
			 e = (double)((wordsInSentence(important)/(endTimer()/60)));
			 f = (int)((wordsInSentence(important)/(endTimer()/60)));
			 g = (int)((e%f)*100);
			 h = (double)(f + (g/100));
			 
			System.out.println(d + " Letters per Mintute");
			System.out.println(h + " Words per Minute");
				System.out.println("------------------------------------------");
		}
		else if(gamemode == 2) {	
			 System.out.println("Please enter what number sentence you'd like to play:");
			 int sentencenum = sc.nextInt();
			 String important2 = getSentence(sentencenum);
			 System.out.println("-----------------Your sentence is:-----------------\n" + important2 + "---------------------------------------------------");
			 sc.nextLine();
			 countdown();
			startTimer();
			String typedwords2 = sc.nextLine();
			
			System.out.println("Nice job! Here is your result!");
			System.out.println("Time: " +endTimer() );
			System.out.println("Errors:" + compareSentences(important2, typedwords2) + "/" + lettersInSentence(important2));
			
			a = (double)((lettersInSentence(important2)/(endTimer()/60)));
			 b = (int)((lettersInSentence(important2)/(endTimer()/60)));
			 c = (int)((a%b)*100);
			 d = (double)(b + (c/100));
			 
			 e = (double)((wordsInSentence(important2)/(endTimer()/60)));
			 f = (int)((wordsInSentence(important2)/(endTimer()/60)));
			 g = (int)((e%f)*100);
			 h = (double)(f + (g/100));
			 
			System.out.println(d + " Letters per Mintute");
			System.out.println(h + " Words per Minute");
			System.out.println("------------------------------------------");
		}
		else if(gamemode == 3){
			break;
		}
		}
		
	}

	// This method returns the local current time as a String
	public static String getTime(){
		LocalTime now = LocalTime.now();
        DateTimeFormatter format = DateTimeFormatter.ofPattern("hh:mm:ss a");
        return now.format(format);
	}

	// This method starts a clock that can be used throughout the program
	public static void startTimer(){
		startTime = System.nanoTime();
	}

	// This method stops the timer clock and returns a double of the seconds and milliseconds of the stopwatch
	public static double endTimer() throws InterruptedException{
		long endTime = System.nanoTime();
		long timeSeconds = ((endTime - startTime)/1000000);
		double decSeconds = timeSeconds/1000.0;
		return decSeconds;
	}

	// This method does a 3 second countdown and prints it to the terminal
	public static void countdown(){
		System.out.println("Starting countdown...");
		for (int i = 0; i < 3; i++) {
			System.out.println(3-i);
			try{
				Thread.sleep(1000);
			}
			catch(InterruptedException e){
				e.printStackTrace();
			}
		}
		System.out.println("Go!");
	}

	// This method sets up a list of sentences to be called from. 
	// This should only be called once prior to getting sentences.
	private static void populateArrayList(){
		File f = new File("sentences.txt");
		try(Scanner fsc = new Scanner(f)){
			while(fsc.hasNextLine()){
				arr.add(fsc.nextLine());
			}
		}
		catch(FileNotFoundException e){
			System.err.println("File not found: " + e.getMessage());
		}
	}

	// This chooses 1 of the 100 sentences in the list to return.
	public static String getSentence(){
		populateArrayList();
		int rand = (int)(Math.random()*100);
		return arr.get(rand);
	}

	// This returns the same sentence for the same integer given.
	public static String getSentence(int index){
		populateArrayList();
		return arr.get(index%100);
	}

	//  This returns the number of letters, spaces, and punctuations in a sentence.
	public static int lettersInSentence(String sent){
		return sent.length();
	}
	
	// This returns the number of words in a sentence
	public static int wordsInSentence(String sent){
		int spaceCount = 0;
		while(sent.indexOf(" ") > -1){
			spaceCount++;
			sent = sent.substring(sent.indexOf(" ")+1);
		}
		return ++spaceCount;
	}

	// This method does a letter by letter comparison of each word and returns the number of errors.
	public static int compareSentences(String given, String typed){
		int errors = 0;
		while(given.length() > 0 && typed.length() > 0){
			if(!given.substring(0,1).equals(typed.substring(0,1)))
				errors++;
			given = given.substring(1);
			typed = typed.substring(1);
		}
		return errors;
	}

}
