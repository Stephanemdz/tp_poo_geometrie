package geometrie;

public class Cercle extends Forme{
        private double rayon;
        private Point centre;

        public Cercle(double rayon, Point centre){
            this.rayon = rayon;
            this.centre = centre;
        }
        public Cercle(double rayon) {
        this(rayon, new Point(0, 0));
        }
        @Override
        public double calculerAire(){
            double aire = Math.PI * (rayon *rayon);
            return aire;
        }
        public double calculerPerimetre(){
            double perimetre = 2 * Math.PI * rayon;
            return perimetre;
        }
}
