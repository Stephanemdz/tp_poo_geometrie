package geometrie;

public class Triangle extends Forme{
    private double coteA;
    private double coteB;
    private double coteC;

    private Triangle(double coteA, double coteB, double coteC, Point position){
        super(position);
        if (coteA <= 0 || coteB <= 0 || coteC <= 0) {
            throw new IllegalArgumentException("Les trois côtés doivent être superieur à 0.");
        }
        if (coteA + coteB <= coteC || coteA + coteC <= coteB || coteB + coteC <= coteA) {
            throw new IllegalArgumentException("ces formes ne peuvent pas formé un triangle.");
        }
        this.coteA = coteA;
        this.coteB = coteB;
        this.coteC = coteC;

    }
    @Override
    public double calculerPerimetre(){
        return coteA + coteB + coteC;
    }
    @Override
    public double calculerAire(){
        double s = calculerPerimetre()/2.0;
        return Math.sqrt(s*(s-coteA) * (s-coteB) * (s-coteC));
    }
}
