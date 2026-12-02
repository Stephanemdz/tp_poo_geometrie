package geometrie;

public class Carre extends Rectangle {
    public Carre(double cote) {
        super(cote, cote);
    }

    public Carre(double cote, Point origine) {
        super(cote, cote, origine);
    }

    public double getCote(){
        return getLongueur();
    }
    public void setCote(double cote){
        setLongueur(cote);
        setLargeur(cote);
    }

}
