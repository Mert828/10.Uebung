package h1;

public class Grid {

    private Cell[][] gridArray;

    // Getter & Setter
    public Cell[][] getGridArray() {
        return gridArray;
    }

    public void setGridArray(Cell[][] gridArray) {
        this.gridArray = gridArray;
    }

    // Konstruktor: baut Grid und setzt Startmuster
    public Grid(Cell[] cells, int gridRows, int gridCols) {
        gridArray = new Cell[gridRows][gridCols];

        // Alle Zellen initialisieren (standard: tot)
        for (int r = 0; r < gridRows; r++) {
            for (int c = 0; c < gridCols; c++) {
                gridArray[r][c] = new Cell(r, c, false);
            }
        }

        // Zellen aus 'cells' auf lebendig setzen, falls im Grid vorhanden
        for (Cell cell : cells) {
            int r = cell.getIndexRow();
            int c = cell.getIndexCol();
            if (r >= 0 && r < gridRows && c >= 0 && c < gridCols) {
                gridArray[r][c].setAlive(true);
            }
        }

        // Nachbarn zählen & Next-Status berechnen
        for (int r = 0; r < gridRows; r++) {
            for (int c = 0; c < gridCols; c++) {
                gridArray[r][c].countLivingNeighbors(gridArray);
            }
        }
    }

    // berechnet die nächste Generation
    public void computeNextGen() {
        int rows = gridArray.length;
        int cols = gridArray[0].length;

        // 1) Für alle Zellen: Nachbarn zählen & Next-Status setzen
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                gridArray[r][c].countLivingNeighbors(gridArray);
            }
        }

        // 2) Alive-Status aktualisieren
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                gridArray[r][c].setAlive(gridArray[r][c].isAliveNextGen());
            }
        }
    }

    // berechnet die n-te Generation
    public void computeGeneration(int n) {
        if (n < 0) return;
        for (int i = 0; i < n; i++) {
            computeNextGen();
        }
    }
}
