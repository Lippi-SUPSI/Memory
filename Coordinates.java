public class Coordinates {
    int x;
    int y;
    Coordinates(int x, int y){
        this.x = x;
        this.y = y;
    }
    Coordinates(Coordinates copy)
    {
        this.y=copy.y;
        this.x=copy.x;


    }
    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }
    public boolean sameControl(Coordinates check)
    {

        return (check.getX()==this.x)&&(check.getY()==this.y);

    }

    
}
