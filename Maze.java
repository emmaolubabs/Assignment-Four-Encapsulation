package userdefault;

import java.util.Random;

public class Maze {
	private Tile [][] grid;             // Attributes
	private int size;
	
	
	public Maze(int size) {
		this.size = size;
		grid = new Tile [size] [size];
		generateMaze();
			
	}
	
	
  // Inputing Methods
	public int getSize() {
		return this.size;
	}
	
	public Tile getTile (int x, int y) {
		return grid[x][y];
	}
	private void generateMaze() {
		// TODO Auto-generated method stub
		Random rand = new Random();
		
		int exitX, exitY;
		do {
			exitX = rand.nextInt(size);
			exitY = rand.nextInt(size);
		} while (exitX == 0 && exitY == 0);
		
		for (int x = 0; x < size; x++) {
			for (int y = 0; y < size; y++) {
				boolean isWall = rand.nextDouble() < 0.2;
				boolean isExit = (x == exitX && y == exitY);
				
				if (x == 0 && y == 0) {
					isWall = false;
					
					if (isExit) {
						isWall = false;
					}
					
				} grid [x][y] = new Tile (isWall, isExit);
			} 
		}
	}
	


}
