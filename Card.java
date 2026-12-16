

public class Card {
    
    char symbol;

    Card(char symbol){
        this.symbol = symbol;
    }

    Card(Card copy){
        this.symbol = copy.getSymbol();
    }

    public void setSymbol(char symbol) {
        this.symbol = symbol;
    }

    public char getSymbol() {
        return symbol;
    }

    boolean coupleFound(Card card){
        return this.symbol == card.getSymbol();
    }

    void print(){
        System.out.println(" " + this.symbol + " ");
    }
    


}
