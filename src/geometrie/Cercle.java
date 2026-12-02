package geometrie;

public class Cercle extends Forme{
        private final double rayon;

    public Cercle(double rayon, Point centre){
            this.rayon = rayon;
    }
        public Cercle(double rayon) {
        this(rayon, new Point(0, 0));
        }
        @Override
        public double calculerAire(){
            return Math.PI * (rayon *rayon);
        }
        public double calculerPerimetre(){
            return 2 * Math.PI * rayon;
        }
}
