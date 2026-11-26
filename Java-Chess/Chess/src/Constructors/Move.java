package Constructors;

public class Move {
    public char piece;
    public char destinationColumn;
    public int destinationRow;
    public char startingColumn;


    public char getPiece() {
        return piece;
    }

    public void setPiece(char piece) {
        this.piece = piece;
    }

    public char getDestinationColumn() {
        return destinationColumn;
    }

    public void setDestinationColumn(char destinationColumn) {
        this.destinationColumn = destinationColumn;
    }

    public int getDestinationRow() {
        return destinationRow;
    }

    public void setDestinationRow(int destinationRow) {
        this.destinationRow = destinationRow;
    }

    public char getStartingColumn() {
        return startingColumn;
    }

    public void setStartingColumn(char startingColumn) {
        this.startingColumn = startingColumn;
    }

    public int getStartingRow() {
        return startingRow;
    }

    public Move( char piece, char destinationColumn, int destinationRow, char startingColumn, int startingRow) {
        this.piece = piece;
        this.destinationColumn = destinationColumn;
        this.destinationRow = destinationRow;
        this.startingColumn = startingColumn;
        this.startingRow = startingRow;
    }

    public void setStartingRow(int startingRow) {
        this.startingRow = startingRow;
    }

    public int startingRow;

}
