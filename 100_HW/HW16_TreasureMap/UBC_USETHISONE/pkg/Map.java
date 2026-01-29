package pkg;
import java.util.Scanner;
import java.util.Random;


public class Map {
	int [][] map;		// 2D Array as a visual representation of the map
	int treasureX;		// Hidden treasure location X coordinate
	int treasureY;		// Hidden treasure location Y coordinate
	int posX;			// Current X position of the player
	int posY;			// Current Y position of the player
	/*
		Initialize the 2D array map with row and column lengths.
		Initialize starting location as 0,0 including the starting map value of 2 for current location.
		Call generateTreasure to create a treasure location.
	*/
	public Map(int row, int column){
	
		this.map = new int[row][column];	
		this.posX = 0;
        this.posY = 0;
        this.map[posX][posY] = this.map[posX][posY] + 2;
	}

	/*
		Generate and X and Y coordinate of the treasure given the size of the map
	*/
	public void generateTreasure(){
	
		treasureX = (int)(Math.random()*(this.map.length - 1));
		treasureY = (int)(Math.random()*(this.map[0].length - 1));
		this.map[treasureX][treasureY] = 5;

	}

	/*
		The position of the player is changed depending on a command given.
		This method should also change map values to indicate where the player is.
		Add 2 if the player is in the current location. (should also update old positons)

		Integer paramter m for move represents the below commands:
		1 - up
		2 - down
		3 - left
		4 - right
		5 - left up
		6 - right up
		7 - left down
		8 - right down

		Returns true if the player location was moved correctly
		Returns false if the player choose an invalid location
	*/
	public boolean move(int m){
	    int nextX = posX;
    int nextY = posY;

    if (m == 1) { nextX--; }       
    else if (m == 2) { nextX++; } 
    else if (m == 3) { nextY--; }  
    else if (m == 4) { nextY++; }  
    else if (m == 5) { nextX--; nextY--; }
    else if (m == 6) { nextX--; nextY++; }
    else if (m == 7) { nextX++; nextY--; }
    else if (m == 8) { nextX++; nextY++; } 
    else { return false; }           

    if (nextX < 0 || nextX >= map.length || nextY < 0 || nextY >= map[0].length) {
        return false;
    }

    this.map[posX][posY] -= 2;
    this.posX = nextX;
    this.posY = nextY;

    this.map[posX][posY] += 2;

    return true;
	}

	/*
		Given 2 integer parameters, check validity of location and move the current positon.
		This method should also change map values to indicate where the player is.
		Add 2 if the player is in the current location. (should also update old positons)

		Returns true if the player location was moved correctly
		Returns false if the player choose an invalid location
	*/
	public boolean move(int row, int col){

		return true;	// Dummy value to make work
	}

	/*
		This method checks for treasure!
		Check the current position of the player
		Adding 1 indicates that the spot has been searched for treasure.
			Only check unchecked spots.
		Returns true if treasure was found, false otherwise.
	*/
	public boolean dig(){
	
	if (this.map[posX][posY] == 3 || this.map[posX][posY] == 8) {
        return false;
    }

    this.map[posX][posY] += 1;

    if (this.posX == treasureX && this.posY == treasureY) {
        return true;
    }

    return false;
}
	}

	/*
		This method prints the location of the treasure.
		Set the map value of the treasure to 7 (7 is the lucky number!)
		Print where the treasure was
		Call printMap()
	*/
	public void printTreasureLoc(){

	}

	/*
		Print the entire map of the 2D array.
	*/
	public void printMap(){
	int i = 0;
	int j = 0;
	while(i < this.map.length){
		while(j < this.map[0].length){
		System.out.print(this.map[i][j] + " ");
		j++;
	}
		System.out.println(" ");
		j = 0;
		i++;
	}
	
	}

}
