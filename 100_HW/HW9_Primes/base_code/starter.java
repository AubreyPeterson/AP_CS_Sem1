/*
 *	Author:
 *  Date:
*/

import java.util.Scanner;

class starter {
    public static boolean checkPrime(int number) {
        int a = 2;
        while (a < number) {
            if (number % a == 0) {
                return false;
            }
            a++;
        }
        return true;
    }

   
    public static void printPrimes(int number) {
        int num = 2;
        while (num < number) {
            if (checkPrime(num)) {
                System.out.println(num);
            }
            num++;
        }
    }

   
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer to find all primes less than it: ");
        int input = sc.nextInt();
        printPrimes(input);
    }
}



