package h1;

public class Cell {
	
	int indexRow;
	public int getIndexRow() {
		return indexRow;
	}
	public void setIndexRow(int indexRow) {
		this.indexRow = indexRow;
	}
	int indexCol;
	public int getIndexCol() {
		return indexCol;
	}
	public void setIndexCol(int indexCol) {
		this.indexCol = indexCol;
	}
	boolean alive;
	public boolean isAlive() {
		return alive;
	}
	public void setAlive(boolean alive) {
		this.alive = alive;
	}
	int numLivingNeighbours;
	public int getNumLivingNeighbours() {
		return numLivingNeighbours;
	}
	public void setNumLivingNeighbours(int numLivingNeighbours) {
		this.numLivingNeighbours = numLivingNeighbours;
	}
	boolean isAliveNextGen;
	public boolean isAliveNextGen() {
		return isAliveNextGen;
	}
	public void setAliveNextGen(boolean isAliveNextGen) {
		this.isAliveNextGen = isAliveNextGen;
	}
	
	public Cell(int indexRow, int indexCol, boolean alive) {
		this.indexRow = indexRow;
		this.indexCol = indexCol;
		this.alive = alive;
	}
	public Cell(int indexRow, int indexCol) {
		this.indexRow = indexRow;
		this.indexCol = indexCol;
	}
	
	private void decideNextStatus() {
		isAliveNextGen = false;
		if(this.isAlive()== true) {
			if(numLivingNeighbours == 2 || numLivingNeighbours == 3) {
				isAliveNextGen = true;
			}
		}else if(numLivingNeighbours == 3){
			isAliveNextGen = true;
		}
	}
	
	public void countLivingNeighbours(Cell[][] gridArray) {
		int r = this.getIndexRow();
		int c = this.getIndexCol();
		
		int n = 0;
		
		for(int i = r-1; i <= r+1; i++) {
			for(int j = c-1; j <= c+1; j++ ) {
				if (i < 0 || j < 0 || i >= gridArray.length || j >= gridArray[i].length) {
	                continue;
	            }
				if(i == r && j == c) {
					continue;
				}
				Cell akt = gridArray[i][j];
				if(akt.alive == true) {
					n++;
				}
			}
			
		numLivingNeighbours = n;
		
		decideNextStatus();
		}
		
		
	}
}
