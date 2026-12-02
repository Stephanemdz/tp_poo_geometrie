package geometrie;

public abstract class Forme {
    private Point position;

    public Forme(){

    }

    public Forme(Point position){
        this.position = position;
    }

    public  Point getPosition() {
        return position;
    }

    public void setPosition(Point position) {}

    public abstract double calculerAire();
    public abstract double calculerPerimetre();
}
