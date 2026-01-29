/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
    public static void main(String args[]) {

        Wizard[] x = new Wizard[100];
        Warrior[] y = new Warrior[100];

        for (int k = 0; k < 100; k++) {
            x[k] = new Wizard();
            y[k] = new Warrior();
        }
        int wizI = 0;
        int warI = 0;
        for (warI = 0; warI < y.length; warI++) {
            Wizard currentWizard = x[wizI];
            Warrior currentWarrior = y[warI];
            if (currentWizard.isDead()) {
                wizI++;
                if (wizI >= x.length) break;
                currentWizard = x[wizI];
            }

            while (!currentWizard.isDead() && !currentWarrior.isDead()) {

                currentWizard.attack(currentWarrior);
                if (currentWarrior.isDead()) {
                    warI++; 
                    break;
                }
                currentWarrior.attack(currentWizard);
                if (currentWizard.isDead()) {
                    wizI++; 
                    break;
                }
            }
            if (wizI >= x.length || warI >= y.length){ 
                break;
            }
        }
        if (wizI >= x.length) {
            int aRemainder = y.length - warI;
            System.out.println("Warriors win with " + aRemainder + " left in their army.");
        }
        else {
            int bRemainder = x.length - wizI;
            System.out.println("Wizards win with " + bRemainder + " left in their army.");
        }
    }
}