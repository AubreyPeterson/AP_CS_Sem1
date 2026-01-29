/*
 *	Author:
 *  Date:
 *	Collaborator(s):
*/

import java.util.Scanner;

class starter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while(true){
            String Bot = getObject();
        System.out.println("Would you like to play the computer? (yes/no/done)");
        String Player = sc.nextLine();
        if (Player.equals("yes")){
            System.out.println("--------------------------------------------------------------\n Please enter rock/paper/scissors:");
            String Battle = sc.nextLine();
            int Points = compare2(Battle , Bot );
            if(Points == 0){
                System.out.println("Its a Tie");
            }
            else if(Points == 1){
                System.out.println("You win");
            }
            else {
                System.out.println("You lost");
            }
            }
         if (Player.equals("no")) {
                System.out.println("How many times should the computer play itself?");
                int rounds = sc.nextInt();
                int i = 0;
                int cm1Wins = 0;
                int cm2Wins = 0;
                int ties = 0;
                  
               
                while(i < rounds){
                    String A = getObject();
                    String B = getObject();
                    int result = compare2(A, B);

                    if (result == 0){
                        ties = ties + 1;
                    } else if (result == 1) {
                        cm1Wins = cm1Wins + 1 ;
                    } else {
                        cm2Wins = cm2Wins + 1;
                    }
                    i = i + 1;
                }
                System.out.println("--------------------------------------------------------------");
                System.out.println("Results after " + rounds + " games:");
                System.out.println("Player 1 wins: " + cm1Wins);
                System.out.println("Player 2 wins: " + cm2Wins);
                System.out.println("Ties: " + ties);
           }
          if(Player.equals("done")){
              System.out.println("--------------------------------------------------------------\n Thanks for playing!");
              break;
          }
         }
    }


public static String getObject() {
        int role = (int)(Math.random()*2+1);
        if (role == 0) {
            return "rock";
        }
        else if (role == 1) {
            return "paper";
        }
        else {
            return "scissors";
        }
    }

    public static int compare2(String a, String b) {
        if (a.equals(b)) {
            return 0;
        }
        if (a.equals("rock") && b.equals("scissors")) {
            return 1;
        }
        if (a.equals("scissors") && b.equals("paper")) {
            return 1;
        }
        if (a.equals("paper") && b.equals("rock")) {
            return 1;
        }
        else {
            return 2;
        }
    }

}