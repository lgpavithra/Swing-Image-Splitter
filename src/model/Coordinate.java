package model;

public class Coordinate {
    /*
    * This is the class for represent coordinates for drawing images.
    * */
    public int x;
    public int y;

    public Coordinate(int x,int y){
        this.x = x;
        this.y = y;
    }

    @Override
    public String toString() {
        String s = "[" + x + ", " + y + "]";
        return s;
    }
}
