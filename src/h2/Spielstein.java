package h2;

public class Spielstein {

    private Spielbrett brett;
    private int currentRow;
    private int currentCol;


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

    public Spielstein(Spielbrett brett, int indexRow, int indexCol){
        this.brett = brett;
        currentRow = indexRow;
        currentCol = indexCol;
    }

    private boolean movesOut(){

        /*
        Die Methode movesOut gibt true zurück, wenn der Spielstein auf einem Feld steht, der als
        Wert von direction etwas gespeichert hat, das dazu führt, dass der Spielstein das Spielbrett
        verlässt.

        Annahme: Es soll nur genau der nächste Schritt betrachtet werden und das Attribut 'boese' ignoriert werden.
         */



        if(brett.getBrett()[currentRow][currentCol].getDirection() == 'U'){
            if(currentRow == 0){
                return true;
            }
        }

        if(brett.getBrett()[currentRow][currentCol].getDirection() == 'D'){
            if(currentRow == brett.getDim() -1){
                return true;
            }
        }

        if(brett.getBrett()[currentRow][currentCol].getDirection() == 'L'){
            if(currentCol == 0){
                return true;
            }
        }

        if(brett.getBrett()[currentRow][currentCol].getDirection() == 'R'){
            if(currentCol == brett.getDim() -1 ){
                return true;
            }
        }


        return false;
    }

    public void go(int n){
        for (int i = 0 ; i < n;i++){
            if(brett.getBrett()[currentRow][currentCol].isBoese()){
                continue;
            }

            if(brett.getBrett()[currentRow][currentCol].getDirection() == 'U'){
                if(currentRow > 0){
                    currentRow--;
                    continue;
                }
            }

            if(brett.getBrett()[currentRow][currentCol].getDirection() == 'D'){
                if(currentRow < brett.getDim() -1){
                    currentRow++;
                    continue;
                }
            }

            if(brett.getBrett()[currentRow][currentCol].getDirection() == 'L'){
                if(currentCol > 0){
                    currentCol--;
                    continue;
                }
            }

            if(brett.getBrett()[currentRow][currentCol].getDirection() == 'R'){
                if(currentCol < brett.getDim() -1 ){
                    currentCol++;

                }
            }

        }

    }


}
