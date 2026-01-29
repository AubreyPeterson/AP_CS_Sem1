/*
	Author: 
	Date: 
	Collaborator(s):
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
	Spiderman Toby = new Spiderman(" Tobey Maguire",48, "Green Goblin");
	Toby.getActor();
	Toby.getAge();
	Toby.getVillain();
	System.out.println("---------------------------------------------------");
	Spiderman Andrew = new Spiderman("Andrew Garfield",40, "Electro");
	Andrew.getActor();
	Andrew.getAge();
	Andrew.getVillain();
	System.out.println("---------------------------------------------------");
	Spiderman Tom = new Spiderman("Tom Holland",27, "The Vulture");
	Tom.getActor();
	Tom.getAge();
	Tom.getVillain();
	System.out.println("---------------------------------------------------");
	Spiderman King = new Spiderman("King Bob",5, "The Mathmatician");
	King.getActor();
	King.getAge();
	King.getVillain();
	}
}
