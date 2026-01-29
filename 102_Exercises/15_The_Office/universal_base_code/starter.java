/*
 *	Author:
 *  Date:
 * 	Collaborator(s):
*/
import pkg.*;
import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		Employee michael = new Employee();
		michael.employeeToString();
		
		Employee Dwight = new Employee(1987,"Dwight","Schrute",4416.66);
		Dwight.employeeToString();
	
		Employee Jim = new Employee(2474,"Jim" , "Halpert",4416.66);
		Jim.employeeToString();
		
		Employee Pam = new Employee(2011,"Pam" , "Beesly",2250);
		Pam.employeeToString();
		
		Employee Carl = new Employee(4032,"Carl" , "Costly",9321);
		Carl.employeeToString();
		
		System.out.println("---------------------------------------------\nEveryone recieves a raise\n---------------------------------------------");
	
		michael.raiseSalary(20);
		Dwight.raiseSalary(35);
		Jim.raiseSalary(50);
		Pam.raiseSalary(10);
		Carl.raiseSalary(9000);
		
		michael.employeeToString();
		System.out.println("Michael's Anual Salary $" + michael.getAnnualSalary());
		
		Dwight.employeeToString();
		System.out.println("Dwight's Anual Salary $" + Dwight.getAnnualSalary());
	
		Jim.employeeToString();
		System.out.println("Jim's Anual Salary $" + Jim.getAnnualSalary());
		
		Pam.employeeToString();
		System.out.println("Pam's Anual Salary $" + Pam.getAnnualSalary());
		
		Carl.employeeToString();
		System.out.println("Carl's Anual Salary $" + Carl.getAnnualSalary());

		
		
	}
}
