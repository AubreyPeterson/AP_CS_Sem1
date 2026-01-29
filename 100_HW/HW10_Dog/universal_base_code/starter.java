/*
 *	Author:Aubrey
 *  Date:
 *	Collaborator(s): 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		
		Dog test = new Dog();
        Dog dog1 = new Dog("Henry");
        dog1.setAge(5);
        Dog dog2 = new Dog("Max", "German Shepherd");
        System.out.println("Dog 1: " + dog1.getName() + ", " + dog1.getAge() + ", " + dog1.getBreed());
        System.out.println("Dog 2: " + dog2.getName() + ", " + dog2.getAge() + ", " + dog2.getBreed());
        System.out.println("--------------------------------------------------------------------------");
        
        boolean dog1Barked = false;
        if (dog1.isSleeping()) {
            System.out.println(dog1.getName() + " is asleep.");
        } else {
            dog1.bark();
            dog1Barked = true;
        }

        if (dog2.isSleeping()) {
            if (dog1Barked) {
                dog2.bark();
            } else {
                System.out.println(dog2.getName() + " is asleep and remains quiet.");
            }
        } else {
          if (dog1Barked) {
                dog2.bark();
            } else {
                System.out.println(dog2.getName() + " is awake but doesn't bark because " + dog1.getName() + " didn't.");
            }
        }
    }
}
