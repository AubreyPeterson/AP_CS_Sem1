/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		int a = (int)(Math.random()*(200-51)+ 51);
		int i = 0;
		int b = 0;
	int[] arr = new int[a];
	for(i=0; i<arr.length; i++){
		b = (int)(Math.random()*(101-1)+1);
		arr[i] = b;

		}
		System.out.println("The minimum value in the array is: " + minimum(arr));
				System.out.println("The Maximum value in the array is: " + maximum(arr));
		System.out.println("The Average value in the array is: " + average(arr));

	}
	
	   public static int minimum(int[] arr) {
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        return min;
    }
    
    public static int maximum(int[] arr) {
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
	}
	 public static double average(int[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        return (double) sum / arr.length;
    }
}
	

