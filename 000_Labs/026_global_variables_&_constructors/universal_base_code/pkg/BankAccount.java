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
}
public BankAccount(String a, double c){
owner = a;
accountNum = nextAccountNumber;
isActive = true;
nextAccountNumber = nextAccountNumber + 1;
}
	// -------METHODS-------
}