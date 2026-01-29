/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
	Scanner sc = new Scanner(System.in);
	
	System.out.println("How many rows would you like for your 2D array?");
	int o = sc.nextInt();
	int row = o;
	System.out.println("How many columns would you like for your 2D array?");
	int p = sc.nextInt();
	int col = p;

	int[][] grid = new int[row][col];

	for(int i = 0; i < grid.length; i++){
		for(int j = 0; j < grid[0].length;j++){
			grid[i][j] = (int)(Math.random()*10 + 1);
		}
	}
	
	System.out.println("--------------------------------------------------------");
	int i = 0;
	int j = 0;
	while(i < grid.length){
		while(j < grid[0].length){
		System.out.print(grid[i][j] + " ");
		j++;
	}
		System.out.println(" ");
		j = 0;
		i++;
	}
	System.out.println("--------------------------------------------------------");
	
	System.out.println("What row would you like to get the average of?");
	int num = sc.nextInt();
	
	double sum = average(grid, num);
	
	System.out.println("The row average is " + sum);
	
	double tol = totalaverage(grid);
	System.out.println("The average of the 2D array is " + tol);
	
  }
  
  public static double average(int[][] grid, int num){
  	double add = 0;
  	for(int i = 0; i < grid[0].length; i++){
  		add += grid[num][i];
  	}
  	add = add/grid[0].length;
  	 return add;
  }
  
  public static double totalaverage(int[][] grid){
  	double total = 0;
  	for(int i = 0; i < grid.length; i++){
  		for(int j = 0; j < grid[0].length; j++){
  			total += grid[i][j];
  		}	
  	}
  	total = total/(grid[0].length*grid.length);
  	 return total;
  }
}
