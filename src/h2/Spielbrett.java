package h2;

public class Spielbrett {
	Feld[][] brett;
	public Feld[][] getBrett() {
		return brett;
	}

	int dim;
	
	public Spielbrett(int dim) {
		this.dim = dim;
		brett = new Feld[dim][dim];
	}
	
	public int getDim() {
		return dim;
	}
	
}
