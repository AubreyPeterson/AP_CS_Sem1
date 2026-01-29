/*
 *	Author:
 *  Date:
*/
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
	int[] arr = new int[1001];
	int i = 0;
	int a = 3;
	int j = 0;
	int b = arr.length;

	while (i < arr.length) {
            arr[i] = a;
            a = a + 3;
            i++;
        }
    while (j < arr.length) {
        System.out.print(arr[j]);
        if (j < arr.length - 1) {
        System.out.print(", ");
        }
        j++;
    }
    System.out.println("-------------------------------------------------------------------------------------");
    
    while(b>=0){
    if(b==arr.length){
    	b = b - 1;
    }
    else{
    	System.out.print(b + ", ");
    	b = b - 1;
    }
    	
}
}
}


