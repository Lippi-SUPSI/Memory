
public class Game {
    
    Grid grid;
    ConsoleInteractionUtils util;
    Game(int dimensions[], ConsoleInteractionUtils util){
        grid = new Grid(dimensions[0], dimensions[1]);
        this.util = util;
    }
    public int[] turn(int numberPairs)
    {
        int coupleFound=0;
        boolean turnNotEnded=true;
        int bonus;
        int points=0;
        System.out.println("normal play:1, bonus play:2");
        bonus=util.readIntegerInRange(1,2);

        while(turnNotEnded && coupleFound < numberPairs)
        {
            

            switch (grid.insert(util.getCoordinate(grid.getHeight(),grid.getWidth()),bonus)){
                case 0:
                    break;
                
                case 1:
                    System.out.println("--------------------------");
                    System.out.println("You chose an empty cell!");
                    System.out.println("--------------------------");
                    break;

                case 2:
                    System.out.println("--------------------------");
                    System.out.println("Same cell choosen!!");
                    System.out.println("--------------------------");
                    break;
                    
                case 3:
                    System.out.println("--------------------------");
                    System.out.println("The cards are not the same!");
                    System.out.println("--------------------------");
                    grid.resetCoord();
                    if(bonus==1)
                        grid.print(-1, -1);
                    turnNotEnded = false;
                    break;

                case 4:
                    //couple found
                    System.out.println("--------------------------");
                    System.out.println("Pair found");
                    System.out.println("--------------------------");
                    if(bonus==2){
                        points++;
                        System.out.println("correct! +2points");
                    }else
                        System.out.println("correct! +1point");
                    points++;
                    coupleFound++;
                    grid.resetCoord();
                    grid.print(-1, -1);
                    if (numberPairs - coupleFound == 1) {
                        grid.removeLastPair();
                        points++;
                        coupleFound++;
                        System.out.println("last pair, automatic point! +1 point");
                        grid.print(-1, -1);
                    }

                    if (coupleFound < numberPairs) {
                        System.out.println("normal play:1, bonus play:2");
                        bonus = util.readIntegerInRange(1, 2);
                    }
                    
                    break;
            }
        }
      
        return new int[]{points,coupleFound};

    }
    public int totPairs()
    {
        return grid.getNumberCells()/2;
    }
    
    public void playGame(Player[] players) {
        grid.print(-1, -1);

        int totPairs = totPairs();

        while (totPairs > 0) {
            for (int i = 0; i < players.length && totPairs > 0; i++) {

                System.out.println("It's " + players[i].getName() + "'s turn");
                int[] points = turn(totPairs);
                totPairs -= points[1];
                players[i].addPoints(points[0]);
            }
        }
    }

    public void leaderboard(Player[] players) {

        for (int i = 0; i < players.length; i++) {
            for (int j = i + 1; j < players.length; j++) {
                if (players[i].getPoints() < players[j].getPoints()) {
                    Player playerCopy = new Player(players[i]);
                    players[i] = new Player(players[j]);
                    players[j] = new Player(playerCopy);
                }
            }
        }
    }

    public void printLeaderboard(Player[] players) {
        leaderboard(players);
        System.out.println("The leaderboard is:");

        int position = 1;

        for (int i = 0; i < players.length; i++) {
            if (i > 0 && players[i].getPoints() != players[i - 1].getPoints()) {
                position = i + 1;
            }
            System.out.println(position + "° place: " + players[i].toString());
        }

        System.out.println("Winner(s):");

        for (int i = 0; i < players.length; i++) {
            if (players[i].getPoints() == players[0].getPoints()) {
            System.out.println(players[i].toString());
            }
        }
    }


}
