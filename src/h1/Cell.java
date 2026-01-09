package h1;

public class Cell {

    private int indexRow;
    private int indexCol;
    private boolean alive;
    private int numLivingNeighbors;
    private boolean isAliveNextGen;

    // Konstruktor mit Status
    public Cell(int indexRow, int indexCol, boolean alive) {
        this.indexRow = indexRow;
        this.indexCol = indexCol;
        this.alive = alive;
        this.numLivingNeighbors = 0;
        this.isAliveNextGen = false;
    }

    // Konstruktor ohne Status (standard: tot)
    public Cell(int indexRow, int indexCol) {
        this(indexRow, indexCol, false);
    }

    // Getter & Setter
    public int getIndexRow() { return indexRow; }
    public void setIndexRow(int indexRow) { this.indexRow = indexRow; }

    public int getIndexCol() { return indexCol; }
    public void setIndexCol(int indexCol) { this.indexCol = indexCol; }

    public boolean isAlive() { return alive; }
    public void setAlive(boolean alive) { this.alive = alive; }

    public int getNumLivingNeighbors() { return numLivingNeighbors; }
    public void setNumLivingNeighbors(int numLivingNeighbors) { this.numLivingNeighbors = numLivingNeighbors; }

    public boolean isAliveNextGen() { return isAliveNextGen; }
    public void setAliveNextGen(boolean aliveNextGen) { this.isAliveNextGen = aliveNextGen; }

    // zählt lebende Nachbarn und setzt numLivingNeighbors & isAliveNextGen
    public void countLivingNeighbors(Cell[][] gridArray) {
        int rows = gridArray.length;
        int cols = gridArray[0].length;

        int count = 0;
        for (int r = indexRow - 1; r <= indexRow + 1; r++) {
            for (int c = indexCol - 1; c <= indexCol + 1; c++) {
                if (r == indexRow && c == indexCol) continue;
                if (r >= 0 && r < rows && c >= 0 && c < cols) {
                    if (gridArray[r][c].isAlive()) {
                        count++;
                    }
                }
            }
        }
        this.numLivingNeighbors = count;
        decideNextStatus();
    }

    // entscheidet den Status der nächsten Generation
    private void decideNextStatus() {
        if (alive) {
            if (numLivingNeighbors < 2) {
                isAliveNextGen = false;           // Einsamkeit
            } else if (numLivingNeighbors == 2 || numLivingNeighbors == 3) {
                isAliveNextGen = true;            // Überleben
            } else {
                isAliveNextGen = false;           // Überbevölkerung
            }
        } else {
            if (numLivingNeighbors == 3) {
                isAliveNextGen = true;            // Fortpflanzung
            } else {
                isAliveNextGen = false;
            }
        }
    }
}
