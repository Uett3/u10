package h1;

public class H1_main {

    public static void main(String[] args) {

        // Startzellen (lebendig)
        Cell[] startCells = {
                new Cell(0, 4),
                new Cell(1, 1),
                new Cell(2, 2),
                new Cell(2, 3),
                new Cell(3, 1),
                new Cell(3, 2)
        };

        // Grid erzeugen (4 Zeilen, 5 Spalten)
        Grid grid = new Grid(startCells, 4, 5);

        System.out.println("Generation 0:");
        printGrid(grid);

        grid.computeNextGen();
        System.out.println("\nGeneration 1:");
        printGrid(grid);

        grid.computeNextGen();
        System.out.println("\nGeneration 2:");
        printGrid(grid);
        grid.computeNextGen();
        System.out.println("\nGeneration 3:");
        printGrid(grid);
    }

    // Hilfsmethode zur Ausgabe des Grids
    private static void printGrid(Grid grid) {
        Cell[][] array = grid.getGridArray();

        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                if (array[i][j].isAlive()) {
                    //System.out.print("1|"+ array[i][j].getNumLivingNeighbors() +" ");
                    System.out.print("1 ");
                } else {
                    //System.out.print("0|"+ array[i][j].getNumLivingNeighbors() +" ");
                    System.out.print("0 ");
                }
            }
            System.out.println();
        }
    }
}
