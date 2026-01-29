/*
 *	Author:
 *  Date:
 *	Collaborator(s):
*/

import pkg.*;
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
	  System.out.println("--- Decoded Messages ---");
        System.out.println(Cipher.encode("6v lvp u5vuy5 y1z5 qpsqy5r"));
        System.out.println(Cipher.encode("sv8vq17r 1r q25 85rq"));
        System.out.println(Cipher.encode("q25 z5l qv wpx85s f 1r gg"));
        String message4 = "z8r8v 6yzzc 64r8 oys sx z8r8v 6y4z6 ty 18t oys 9yqz";
        System.out.println(Cipher.keyedEncode(message4, 33));
        System.out.println(Cipher.encode("29y4 v4 v2q9w1r 05sr5l wpx85s 1r z5l qv d"));
        String message6 = "a8 1oy 92 1kx rxdj in 4";
        System.out.println(Cipher.keyedEncode(message6, 8));
        
        String message7 = "549q94u8 q3t sxys0u3 q7u 2e vqb47y9u bq7yqr1u 3q2u8";
               message7 = (Cipher.keyedEncode(message7, 13));
         System.out.println(Cipher.keyedEncode(message7, 29));
        
        System.out.println(Cipher.encode("lvpo5 rp775rr4pyyl 7vxuy5q56 q25 41srq r57q1vw"));
        System.out.println("------------------------");
        
       System.out.println("--------------Hard Messages----------------");

        String message1 = "u4y i1e i5 i6ita5c 314c1i66e1 i5f by6i5 hea5c zbi58 u4y";
        System.out.println("Message 1: " + message1);
        int i = 1;

        while (i <= 36 && i >= 1) { 
            System.out.println("Key " + i + ": " + Cipher.keyedEncode(message1, i));
            i++; 
        }

        String message2 = "amlb mfhp7fcj jlgq fo tap s9a bjlslql aflipa lb hlg9b 210z t9ct";
        System.out.println("\nMessage 2: " + message2);
        int j = 1;
       
        while (j < 36 || j == 1) {
            System.out.println("Key " + j + ": " + Cipher.keyedEncode(message2, j));
            j++;
        }

        System.out.println("------------------------");

	}
}
