import geometrie.*;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Forme> formes = new ArrayList<>();
        formes.add(new Rectangle(5, 3));
        formes.add(new Carre(4));
        formes.add(new Cercle(2.5));
        formes.add(new Triangle(3, 4, 5));

        double aireTotale = 0;
        for (Forme f : formes) {
           aireTotale += f.calculerAire();
        }
        System.out.println("aire total = " + aireTotale);
        double airmax = 0;
        for (Forme f : formes) {
            if (f.calculerAire()> airmax){
                airmax = f.calculerAire();
            }
        }
        System.out.println("air max = " + airmax);
    }
}
