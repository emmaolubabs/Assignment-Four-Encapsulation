package userdefault;

  // Attributes
public class Player {
	private int playerX;
	private int playerY;
	private int energy;
	
	public Player (int energy) {
		this.playerX = 0;
		this.playerY = 0;
		this.energy = energy;
		
		
	}
	
	// getters for the attributes
	public int getPlayerX() {
		return this.playerX;
	}
	
	public int getPlayerY() {
		return this.playerY;
	}
	
	// Methods as requested
	public void moveUp() {
		this.playerY = this.playerY + 1;
	}
	
	public void moveDown() {
		this.playerY = this.playerY - 1;
	}
	
	public void moveLeft() {
		this.playerX = this.playerX - 1;
	}
	
	public void moveRight() {
		this.playerX = this.playerX + 1;
	}
	
	// Enforced method for energy as well
	public int getEnergy() {
		return this.energy;
	}
	
	public void decreaseEnergy() {
		this.energy = this.energy - 1;
	}

}
