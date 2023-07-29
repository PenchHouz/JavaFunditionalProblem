package comp1110.lab2;

public class Coordinate {
    private int x;
    private int y;

    public Coordinate(int x, int y) {
        this.x = x;
        this.y = y;
    }
    public Coordinate(int v ) {
        this.x = v;
        this.y = v;
    }

    public void setX(int a){
        this.x = a;
    }
    public void setY(int a){
        this.y = a;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public String toString(){
        String out = "("+this.x+", "+this.y+")";
        return out;
    }

}
