/*
 *	Author:Aubrey Peterson
 *  Date: 9/9/25
 *	Collaborator(s): 
*/
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
Scanner sc = new Scanner(System.in);
System.out.print("Please enter a number: ");
int number = sc.nextInt();
int num1 = number + 1;
int num2 = number + 2;
int num3 = number + 3;
int num4 = number + 4;
int num5 = number + 5;
int mult1 = number * 1;
int mult2 = number * 2;
int mult3 = number * 3;
int mult4 = number * 4;
int mult5 = number * 5;
double numdiv100 = number * 0.01;
double numdiv10 = number * 0.1;
System.out.println("here are the next 5 numbers: " + num1 + "," + num2 + "," + num3 + "," + num4 + "," + num5);
System.out.println("here are the next 5 multiples of " + number + ": " + mult1 + "," + mult2 + "," + mult3 + "," + mult4 + "," + mult5);
System.out.println("here is " + number + "divided by 100: " + numdiv100);
System.out.println("here is " + number + "divided by 10: " + numdiv10);
	}
}
