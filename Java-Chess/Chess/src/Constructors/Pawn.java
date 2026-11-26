package Constructors;
public class Pawn {
    public int currentRow;
    public int currentColumn;
    public final int value = 1;

    public Pawn(int startingRow, int startingColumnNum) {
        this.currentRow = startingRow;
        this.currentColumn = startingColumnNum;
    }


    public boolean isValidPawnMove(Move move){
        int destinationRow = move.getDestinationRow() -1;
        int destinationCol = move.getDestinationColumn() - 'A';
        //if pawn is still at spawn it can move 2 tiles, and the same column
        if(currentRow == 1 && destinationRow == currentRow + 2  && destinationCol == currentColumn){
            return true;
        }
        //upon making 1 move the pawn is only able to move only 1 tile
        if(destinationRow == currentRow + 1 && currentColumn == destinationCol){
            return true;
        }

        // diko sure hehe basta pag sa diagonal left or right niya pede mag take
        return destinationRow == currentRow + 1 && Math.abs(currentColumn - move.getDestinationColumn()) == 1;
    }
}
