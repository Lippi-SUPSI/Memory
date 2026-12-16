public class Player {

    int points;
    String name;

    Player(String name){
        this.points = 0;
        this.name = name;
    }

    public int getPoints() {
        return points;
    }

    public String getName() {
        return name;
    }

    void addPoint(){
        points++;
    }
    
}
