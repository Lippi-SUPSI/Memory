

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
        game.grid.print();

        

    }
}
