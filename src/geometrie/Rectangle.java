package geometrie;

public class Rectangle extends Forme{
    private double longueur;
    private double largeur;
    private Point origine;

    public Rectangle(double longueur, double largeur){
        this(longueur, largeur, new Point(0,0));
    }
    public Rectangle(double longueur, double largeur, Point origine){
        this.longueur = longueur;
        this.largeur = largeur;
        this.origine = (origine != null) ? new Point(origine.getX(), origine.getY()) : new Point(0,0);
    }
    double aire = 0;
    double perimetre =0;
    public double calculerAire(){
        aire = (longueur*largeur);
        return aire;
    }

    @Override
    public double calculerPerimetre() {
        return perimetre = (2*(longueur + largeur));
    }



    public int comparerAires(Rectangle r){
        this.calculerAire();
        r.calculerAire();
        double comparer = (this.aire - r.aire);
        if(comparer<0) {
            return 1;
        }
        else if (comparer>0){
            return -1;
        }
        else{
            return 0;
        }
    }

    public void redimensionner(double nouvelleLongueur, double nouvelleLargeur) {
        if (nouvelleLongueur <= 0 || nouvelleLargeur <= 0) {
            throw new IllegalArgumentException("Les dimensions doivent être strictement positives.");
        }
        this.longueur = nouvelleLongueur;
        this.largeur = nouvelleLargeur;
    }

    public double getLongueur(){
        return longueur;
    }
    public double getLargeur(){
        return largeur;
    }
    /* ici getOrigine retourne une copie parce qu'elle ne doit pas être égale à ce */
    public Point getOrigine() {
        return new Point(this.origine.getX(), this.origine.getY());
    }

    public void setLongueur(double longueur){
        if (longueur <= 0){
            throw new IllegalArgumentException("cette valeur doit etre supérieur a 0");
        }
        this.longueur = longueur;
    }
    public void setLargeur(double largeur){
        if (largeur <= 0){
            throw new IllegalArgumentException("cette valeur doit superieur a 0");
        }
        this.largeur = largeur;
    }
    public void setOrigine(Point origine) {
        if (origine == null) {
            throw new IllegalArgumentException("L'origine ne peut pas être null.");
        }
        this.origine = new Point(origine.getX(), origine.getY());
    }
}
