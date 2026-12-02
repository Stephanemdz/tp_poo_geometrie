package geometrie;

public class Point {
    private double x;
    private double y;

    public Point(){
        this(0.0 , 0.0);
    }

    public Point(double x, double y){
        this.x = x;
        this.y = y;
    }

    public void translater(double dx , double dy){
        this.x += dx;
        this.y += dy;
    }
    public double distance(Point autre){
        return Math.hypot(autre.x - this.x , autre.y -this.y);
    }

    public double getX(){
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    @Override
    public String toString() {
        return "(" + this.x + ", " + this.y + ")";
    }
}
