package geometrie;

public class Cercle {
        private double rayon;
        private Point centre;

        public Cercle(double rayon, Point centre){
            this.rayon = rayon;
            this.centre = centre;
        }
        public Cercle(double rayon) {
        this(rayon, new Point(0, 0));
        }
        public void calculerAire(){
            double aire = Math.PI * (rayon *rayon);
        }
        public void calculerPerimetre(){
            double perimetre = 2 * Math.PI * rayon;
        }
}
