package h1;

public class Grid{
	
	Cell[][] gridArray;
	
	public Cell[][] getGridArray(){
		return gridArray;
	}
	
	public void setGridArray(Cell[][] gridArray) {
		this.gridArray = gridArray;
	}
	
	public Grid(Cell[] cells, int gridRows, int gridCols) {
		gridArray = new Cell[gridRows][gridCols];
		
		for(int i = 0; i < gridRows; i++) {
			for(int j = 0; j < gridCols; j++) {
				gridArray[i][j] = new Cell(i, j, false);
			}
		}
		
		for(Cell cell : cells) {
			int i = cell.getIndexRow();
			int j = cell.getIndexCol();
			
			if(i < gridRows && i >=0 && j < gridCols && j >= 0) {
				gridArray[i][j].setAlive(true);
			}
		}
		
		for(int i = 0; i < gridRows; i++) {
			for(int j = 0; j < gridCols; j++) {
				gridArray[i][j].countLivingNeighbours(gridArray);
			}
		}
	}
	
	public void computeNextGen() {
			for(int i = 0; i < gridArray.length; i++) {
				for(int j = 0; j < gridArray[i].length; j++) {
					gridArray[i][j].setAlive(gridArray[i][j].isAliveNextGen());
				}
			}

	}
	
	public void computeGeneration(int n) {
		for (int m = 1; m <= n; m++) {
			 for (int i = 0; i < gridArray.length; i++) {
		            for (int j = 0; j < gridArray[i].length; j++) {
		                gridArray[i][j].countLivingNeighbours(gridArray);
		            }
		        }
			 computeNextGen();
		}
	}
}
