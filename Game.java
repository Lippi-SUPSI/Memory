
public class Game {
    
    Grid grid;
    ConsoleInteractionUtils util;
    Game(int dimensions[]){
        grid = new Grid(dimensions[0], dimensions[1]);
        util= new ConsoleInteractionUtils();
    }
    public int turno()
    {
        int coupleFound=0;
        boolean turnNotEnded=true;
        while(turnNotEnded)
        {
            switch (grid.insert(util.getCoordinate(grid.getHeight(),grid.getWidth()))){
                case 1:
                    System.out.print("empty cell\n");


                case 2:
                    System.out.print("same cell choosen");
                    
                case 3:


                    grid.resetCoord();
                    turnNotEnded=false;

                case 4:
                    //couple found

                    coupleFound++;
                    grid.resetCoord();

            }


        }
      
        return coupleFound;

    }
    public int totPairs()
    {
        return grid.getNumberCells()/2;


    }


}
