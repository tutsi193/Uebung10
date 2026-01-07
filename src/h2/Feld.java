package h2;

public class Feld {
	boolean boese;
	public boolean isBoese() {
		return boese;
	}
	public void setBoese(boolean boese) {
		this.boese = boese;
	}
	char direction;
	public char getDirection() {
		return direction;
	}
	public void setDirection(char direction) {
		this.direction = direction;
	}
	
	public Feld(boolean boese, char direction) {
		this.boese = boese;
		this.direction = direction;
	}
}
