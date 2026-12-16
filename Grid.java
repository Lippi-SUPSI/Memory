//i=x j=y
public class Grid {

    Card[][] grid;
    Coordinates coordinate1;
    Coordinates coordinate2;
    Grid(int height, int width) {
        coordinate1 = new Coordinates(-1, -1);
        coordinate2 = new Coordinates(-1, -1);

        if (height <= 0 || width <= 0 || height * width > Constants.MAX_NR_CELLS || height * width % 2 != 0) {
            height = 13;
            width = 13;
        }

        grid = new Card[height][width];
        
        char character = 34;
        int counter = 0;
        for(int i = 0; i < height; i++){
            for(int j = 0; j < width; j++){
                grid[i][j] = new Card(character);
                counter++;
                if(counter%2==0){
                    character++;
                }
            }

        }

        for(int i = 0; i < height; i++){
            for(int j = 0; j < width; j++){
                int coordinateHeight = (int) (Math.random() * height);
                int coordinateWidth = (int) (Math.random() * width);
                //(int) (Math.random() * limite);
                Card x = new Card(grid[i][j]);
                grid[i][j] = new Card(grid[coordinateHeight][coordinateWidth]);
                grid[coordinateHeight][coordinateWidth] = new Card(x);
                
            }

        }
    }



    void print() {
        // Print indices for columns
        System.out.print("    "); // initial space for row indices
        for (int i = 0; i < grid[0].length; i++) {
            System.out.printf(" %2d ", i);
        }
        System.out.println();

        // Print grid content
        for (int i = 0; i < grid.length; i++) {
            // Print top border for row
            System.out.print("    "); // initial space for row indices
            for (int j = 0; j < grid[i].length * 4 + 1; j++) {
                System.out.print("-");
            }
            System.out.println();

            // Print row index
            System.out.printf(" %2d |", i);

            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j].getSymbol()== ' '||(i==coordinate1.getX()&&j==coordinate1.getY())|| i==coordinate2.getX()&&j==coordinate2.getY()) {
                    grid[i][j].print();
                }
                 else {
                    System.out.print(" ! ");
                }
                System.out.print("|");
            }
            System.out.println();
        }

        // Print bottom border for last row
        System.out.print("    "); // initial space for row indices
        for (int i = 0; i < grid[0].length * 4 + 1; i++) {
            System.out.print("-");
        }
        System.out.println();
    }

    





    
    

    public char getGrid(int x, int y) {
        return grid[x][y].getSymbol();
    }

}