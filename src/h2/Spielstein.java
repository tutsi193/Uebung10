package h2;

public class Spielstein {
	int currentRow;
	public int getCurrentRow() {
		return currentRow;
	}
	public void setCurrentRow(int currentRow) {
		this.currentRow = currentRow;
	}
	int currentCol;
	public int getCurrentCol() {
		return currentCol;
	}
	public void setCurrentCol(int currentCol) {
		this.currentCol = currentCol;
	}
	Spielbrett brett;
	public Spielbrett getBrett() {
		return brett;
	}
	public void setBrett(Spielbrett brett) {
		this.brett = brett;
	}
	
	public Spielstein(Spielbrett brett, int indexRow, int indexCol) {
		this.currentRow = indexRow;
		this.currentCol = indexCol;
		this.brett = brett;
	}
	
	private boolean movesOut() {
		Feld[][] temp = brett.getBrett();
		int i = this.currentRow;
		int j = this.currentCol;
		
		char wert = temp[i][j].getDirection();
		
		if(wert == 'U' && currentRow -1 >= 0) {
			return false;
		}
		if(wert == 'D' && currentRow +1 < brett.getDim()) {
			return false;
		}
		if(wert == 'L' && currentCol -1 >= 0) {
			return false;
		}
		if(wert == 'R' && currentCol +1 < brett.getDim()){
			return false;
		}
		return true;
	}
	
	public void go(int n) {
		if(n > 0) {
			Feld[][] akt = brett.getBrett();
					
			for(int m = 0; m < n; m++) {
				
				Feld feld = akt[currentRow][currentCol];
				
				if(feld.isBoese()) {
					return;
				}
				
				char d = feld.getDirection(); 
				
				if(d == 'U' && currentRow -1 >= 0) {
					this.currentRow = currentRow -1;
				}else if(d == 'D' && brett.getDim() > currentRow +1) {
					this.currentRow = currentRow +1;
				}else if(d == 'L' && currentCol -1 >= 0) {
					this.currentCol = currentCol -1;
				}else if(d == 'R' && brett.getDim() > currentCol +1) {
					this.currentCol = currentCol +1;
				}else {
					return;
				}
			}
		}
	}	
}
