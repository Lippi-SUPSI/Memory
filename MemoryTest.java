class Constants {
    static final int MAX_NR_CELLS = 186;
}


public class MemoryTest {
    public static void main(String[] args) {
        //personalizzazione 1: Classifica completa ordinata 
        //personalizzazione 2: se due giocatori pareggiano prendono la stessa posizione in classifica
        
        System.out.println("-----------------------------------------------------");
        System.out.println("Welcome to The Memory Game, made by Livio and Lorenzo");
        System.out.println("-----------------------------------------------------");
        System.out.println("Enter the number of players");
        ConsoleInteractionUtils util = new ConsoleInteractionUtils();

        Player[] players = new Player[util.readIntegerInRange(2, 6)];
        
        for(int i = 0; i < players.length; i++){
            System.out.print("Enter the name of player " + (i+1) + " : ");
            players[i] = new Player(util.readStringAndEnsureIsNotEmptyOrWhiteSpaces());
        }

        Game game = new Game(util.getGridDimensions(), util);

        game.playGame(players);
        game.printLeaderboard(players);
        util.closeScanner();
        //ciao
    }
}
