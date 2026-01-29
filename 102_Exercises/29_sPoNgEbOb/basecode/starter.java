/*
	Author:
	Date:
*/
import java.util.*;

class starter {
	public static void main(String args[]) {
      Scanner sc = new Scanner(System.in);
        System.out.println("Please enter a word or phrase:");
        String words = sc.nextLine();

        System.out.println(spongeCase(words));
    }

    public static String spongeCase(String words) {
        String ans = "";
        for (int i = 0; i < words.length(); i++) {
            String letter = words.substring(i, i + 1);
            
            if (i % 2 == 1) {
                ans += letter.toUpperCase();
            } else {
                ans += letter.toLowerCase();
            }
        }
        return ans;
    }
}