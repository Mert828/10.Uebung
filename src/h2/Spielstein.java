package h2;

public class Spielstein {

    private int currentRow;
    private int currentCol;
    private Spielbrett brett;

    public Spielstein(Spielbrett brett, int indexRow, int indexCol) {
        this.brett = brett;
        this.currentRow = indexRow;
        this.currentCol = indexCol;
    }

    // Getter & Setter
    public int getCurrentRow() {
        return currentRow;
    }

    public void setCurrentRow(int currentRow) {
        this.currentRow = currentRow;
    }

    public int getCurrentCol() {
        return currentCol;
    }

    public void setCurrentCol(int currentCol) {
        this.currentCol = currentCol;
    }

    public Spielbrett getBrett() {
        return brett;
    }

    public void setBrett(Spielbrett brett) {
        this.brett = brett;
    }

    // Gibt true zurück, wenn der nächste Schritt das Spielfeld verlassen würde
    private boolean movesOut() {
        Feld[][] feld = brett.getBrett();
        int dim = brett.getDim();

        char dir = feld[currentRow][currentCol].getDirection();

        int nextRow = currentRow;
        int nextCol = currentCol;

        if (dir == 'U') {
            nextRow--;
        } else if (dir == 'D') {
            nextRow++;
        } else if (dir == 'L') {
            nextCol--;
        } else if (dir == 'R') {
            nextCol++;
        }

        return (nextRow < 0 || nextRow >= dim || nextCol < 0 || nextCol >= dim);
    }

    // Führt n Züge aus
    public void go(int n) {
        if (n == 0) {
            return;
        }

        for (int i = 0; i < n; i++) {

            Feld[][] feld = brett.getBrett();
            int dim = brett.getDim();

            Feld currentField = feld[currentRow][currentCol];

            // Wenn das AKTUELLE Feld boese ist → stehen bleiben
            if (currentField.isBoese()) {
                continue;
            }

            char dir = currentField.getDirection();

            int nextRow = currentRow;
            int nextCol = currentCol;

            if (dir == 'U') {
                nextRow--;
            } else if (dir == 'D') {
                nextRow++;
            } else if (dir == 'L') {
                nextCol--;
            } else if (dir == 'R') {
                nextCol++;
            }

            // Wenn der Zug aus dem Brett hinausführen würde → stehen bleiben
            if (nextRow < 0 || nextRow >= dim || nextCol < 0 || nextCol >= dim) {
                continue;
            }

            // Bewegen
            currentRow = nextRow;
            currentCol = nextCol;
        }
    }
}

