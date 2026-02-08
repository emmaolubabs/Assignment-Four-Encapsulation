package userdefault;

import java.util.Scanner;



public class Main {
	
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);

		int mazeSize = 8;
		int energy = 12;
		
		// Initializing Objects
		Maze maze = new Maze(mazeSize);
		Player player = new Player(energy);
		
		boolean running = true;
		
		System.out.println("Ready, Start....");
	
		while(running && player.getEnergy() > 0) {
			System.out.println("Player position: (" + player.getPlayerX() + "," + player.getPlayerY() +")");
			System.out.println("Energy;" + player.getEnergy());
			System.out.println("Make your Move (W/A/S/D): ");
			
			// Enforcing the Movement rules
			// First we get fixed position of the player
			String dir = s.nextLine().toUpperCase();
			int nextX = player.getPlayerX();
			int nextY = player.getPlayerY();
			
			// This for the calculation of intended move, using if and else statements, depending on the move selected the player moves based on the fixed position and continues from there
			if(dir.equals("W")) {
				nextY++;
				} 
			else if (dir.equals("S")) {
					nextY--;
					} 
					
					
			else if (dir.equals("D")) {
						nextX++;
						} 
			else if (dir.equals("A")) {
						nextX--;
						} else {
							System.out.println("invalid selection, Use given keys"); // if any other than the selected Keys are selected an error comes up
							continue; // to ensure there is a continuation
						}
					
				if (nextX >= 0 && nextX < mazeSize && nextY >= 0 && nextY < mazeSize) {
					if(maze.getTile (nextX, nextY).isWall()) {
						System.out.println("You just hit a wall"); // Hitting the boundary.
			} else {
				if(dir.equals("W")) player.moveUp();
				if(dir.equals("S")) player.moveDown();
				if(dir.equals("D")) player.moveRight();
				if(dir.equals("A")) player.moveLeft();
				
				player.decreaseEnergy(); // Energy is used when advanced hence reduction
				
				//Detecting wins and Loses
				if(maze.getTile(player.getPlayerX(), player.getPlayerY()).isExit()) {
					System.out.println("You just Escaped, You are Free!");
					break; // this is to end the loop, since there is an exit no need to continue.
				}
				
			}
					
					} else {
						System.out.print("Unable to leave!");
					}
				}
		}
		

}
