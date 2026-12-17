public class Player {

    int points;
    String name;

    Player(String name){
        this.points = 0;
        this.name = name;
    }
    Player(Player copy)
    {
        this.name=copy.getName();
        this.points=copy.getPoints();
    }

    public int getPoints() {
        return points;
    }

    public String getName() {
        return name;
    }

    void addPoints(int morePoints){
        points=points+morePoints;
    }
    
    public String toString() {

        return this.name+" with "+ this.points+" points!";
    }
}
