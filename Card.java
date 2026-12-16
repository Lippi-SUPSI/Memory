public class Card {
    
    char symbol;

    Card(char symbol){
        this.symbol = symbol;
    }

    Card(Card copy){
        this.symbol = copy.print();
    }

    public void setSymbol(char symbol) {
        this.symbol = symbol;
    }

    public char print() {
        return symbol;
    }

    boolean coupleFound(Card card){
        return this.symbol == card.print();
    }

    


}
