/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("What is your base number?");
		int base = sc.nextInt();
		System.out.println("What is you exponent number?");
		int exponent = sc.nextInt();
		System.out.println(Pow(base,exponent));
	}
	public static int Pow(int base, int exponent) {
		int answer = 0;
		while(exponent != 0) {
		answer = base*base;
		exponent = exponent-1;
		}
	return answer;
}
}
