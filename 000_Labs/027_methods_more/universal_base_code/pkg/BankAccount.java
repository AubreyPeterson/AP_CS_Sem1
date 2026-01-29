/*
 *	Author:  
 *  Date: 
*/

package pkg;
import java.util.*;

public class BankAccount {
	// -------GLOBAL VARIABLES-------
private String owner;
private int accountNum;
private double ballance;
private boolean isActive;
private static int nextAccountNumber = (int)(Math.random()*(1000-50)+50);
	// -------CONSTRUCTORS-------
public BankAccount(){
owner = " ";
accountNum = nextAccountNumber;
isActive = true;
nextAccountNumber = nextAccountNumber + 1;
ballance = 0;
}
public BankAccount(String a, double c){
owner = a;
accountNum = nextAccountNumber;
isActive = true;
nextAccountNumber = nextAccountNumber + 1;
ballance = c;
checkBallance(a,c);
displayAccountInfo(a,accountNum, c);
}
	// -------METHODS-------
	public static void checkBallance(String a, double c){
		System.out.println(a + "'s Ballance is:" + c);
		return;
	}
;	public static void displayAccountInfo(String a,int accountNum, double c){
		System.out.println(a);
		System.out.println(accountNum);
		System.out.println("true");
		System.out.println(c);
		
	}
	
}	
	