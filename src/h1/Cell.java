package h1;

public class Cell {
    private int indexRow;
    private int indexCol;
    private boolean alive;
    private int numLivingNeighbors;
    private boolean isAliveNextGen;

    //Die Klasse besitzt die Getter und Setter zu allen Attributen.
    public int getIndexRow() {
        return indexRow;
    }
    public void setIndexRow(int indexRow) {
        this.indexRow = indexRow;
    }
    public int getIndexCol() {
        return indexCol;
    }
    public void setIndexCol(int indexCol) {
        this.indexCol = indexCol;
    }
    public boolean isAlive() {
        return alive;
    }
    public void setAlive(boolean alive) {
        this.alive = alive;
    }
    public int getNumLivingNeighbors() {
        return numLivingNeighbors;
    }
    public void setNumLivingNeighbors(int numLivingNeighbors) {
        this.numLivingNeighbors = numLivingNeighbors;
    }
    public boolean isAliveNextGen() {
        return isAliveNextGen;
    }
    public void setAliveNextGen(boolean isAliveNextGen) {
        this.isAliveNextGen = isAliveNextGen;
    }


    public Cell(int indexRow, int indexCol, boolean alive){
        this.indexRow = indexRow;
        this.indexCol = indexCol;
        this.alive = alive;
        numLivingNeighbors = 0;
    }

    public Cell(int indexRow, int indexCol){
        this.indexRow = indexRow;
        this.indexCol = indexCol;
        numLivingNeighbors = 0;
    }

    public void countLivingNeighbors(Cell[][] gridArray){

        numLivingNeighbors = 0;
        for (int i = indexRow-1; i < indexRow+2; i++){
            for (int j = indexCol-1; j< indexCol+2; j++){


                if (i < 0 || j < 0 || i >= gridArray.length || j >= gridArray[0].length) {
                    continue;
                }


                if (i == indexRow && j == indexCol) {
                    continue;
                }
                            if (gridArray[i][j].isAlive()){
                                numLivingNeighbors++;
                            }


                        }

                    }
                    decideNextStatus();
                }






    private void decideNextStatus(){

        isAliveNextGen = false;
        if (isAlive() && ((numLivingNeighbors == 2) || (numLivingNeighbors ==3))){
            isAliveNextGen = true;


        }
        if (!isAlive() &&  (numLivingNeighbors ==3 )){
            isAliveNextGen = true;
        }
    }
}

