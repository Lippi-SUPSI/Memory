

class Constants {
    static final int MAX_NR_CELLS = 186;
}





public class MemoryTest {
    public static void main(String[] args) {
        System.out.println("Enter the number of players");
        ConsoleInteractionUtils util = new ConsoleInteractionUtils();


        Player[] players = new Player[util.readIntegerInRange(2, 6)];
        
        for(int i = 0; i < players.length; i++){
            System.out.print("Enter the name of player " + (i+1) + " : ");
            players[i] = new Player(util.readStringAndEnsureIsNotEmptyOrWhiteSpaces());
        }

        Game game = new Game(util.getGridDimensions());

        int totPairs=game.totPairs();
        
        while(totPairs>0){
            for(int i=0;i<players.length;i++)
            {
                int points=game.turno();
                totPairs-=points;
                players[i].addPoints(points);
            }
        }

        //riordina la classidica per ordinare l'array di player in maniera che siano ordinati in base ai punti
        for(int i=0;i<players.length;i++)
        {
            for(int j=0;i<players.length;i++)    
            {
                if(players[i].getPoints()<players[j].getPoints())
                {
                    Player playerCopy=new Player(players[i]);
                    players[i]=new Player(players[j]);
                    players[j]= new Player(playerCopy);

                }

            }

        }
        System.out.println("la classifica è:");
        for(int i=0;i<players.length;i++)
        {
            System.out.println("al "+ (i+1)+"° posto abbiamo:\n");
            System.out.print(players[i].toString());
        }

        

    }
}
