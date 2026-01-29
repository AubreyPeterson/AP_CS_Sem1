/*
   * Author:
   * Date:
   * Collaborator(s):
*/
import java.util.Scanner;
class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Write something to be translated to pig latin:");
		String sentence = sc.nextLine();
		System.out.println("--------------------------------------\n Here it is translated in Pig Latin:");

			
		
		int start = 0;
		int end = 1;
		
		String[] arr = new String[sentence.length()];
		for(int b = 0; b < sentence.length(); b++ , start++, end++ ){
			arr[b] = sentence.substring(start,end);
		}
		end = 1;
		start = 0;
		int pause = 0;
		int recorder = 0;
		for(int b = 0; b<sentence.length(); b++ , end++, pause++){
			
			if(arr[b].equals(" ")){
				System.out.print(sentence.substring(start + 1,end - 1) + arr[sentence.indexOf(sentence.charAt(start))] + "ay ");
				
				start = pause + 1;
				
			if((start - 1) == sentence.lastIndexOf(" ")){
					System.out.println(sentence.substring(start + 1) + arr[sentence.indexOf(sentence.charAt(start))] + "ay");
					
					
				}
			}
			
		}
	}
}

