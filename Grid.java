//i=x j=y
public class Grid {

    Card[][] grid;
    Coordinates coordinate1;
    Grid(int height, int width) {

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
                Card x = new Card(grid[i][j]);
                grid[i][j] = new Card(grid[coordinateHeight][coordinateWidth]);
                grid[coordinateHeight][coordinateWidth] = new Card(x);
                
            }

        }
    }

    public int insert(Coordinates choosen,int bonus)
    {
        if(isEmptyCoord(choosen))
            return 1;
        if(coordinate1==null)
        {
            coordinate1=new Coordinates(choosen);
            if(bonus==1)
                print(-1, -1);
            return 0;
        }
        else
        {
            if(coordinate1.sameControl(choosen)){
                return 2;
            }
            if(bonus==1)
                print(choosen.getX(), choosen.getY());
            
            if(grid[choosen.getX()][choosen.getY()].coupleFound(grid[coordinate1.getX()][coordinate1.getY()]))
            {   
                grid[choosen.getX()][choosen.getY()].setSymbol(' ');
                grid[coordinate1.getX()][coordinate1.getY()].setSymbol(' ');
                return 4;
            }
            else{
                return 3;
            } 
                
        }
    }
    public boolean isEmptyCoord(Coordinates chosen)
    {
        if(grid[chosen.getX()][chosen.getY()].getSymbol()==' ')
        {
            return true;
        }
        return false;
    }
    
    


    void print(int x, int y) {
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
                if (grid[i][j].getSymbol() == ' ' ||
                (coordinate1 != null && i == coordinate1.getX() && j == coordinate1.getY()) || (i == x && j == y)){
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

    void resetCoord()
    {
        coordinate1=null;
    }

    public void removeLastPair() {
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j].getSymbol() != ' ') {
                    grid[i][j].setSymbol(' ');
                }
            }
        }
    }
    

    public int getNumberCells()
    {

        return grid.length*grid[0].length;
    }
    public int getHeight()
    {
        return grid.length;
    }
    public int getWidth()
    {
        return grid[0].length;
    }

}