import geometrie.Point;

public class Main {
    public static void main(String[] args) {
        Point origine = new Point();
        Point p1 = new Point(1, 2);
        Point p2 = new Point(4, 6);

        System.out.println("Origine : " + origine);
        System.out.println("Distance p1 -> p2 : " + p1.distance(p2));

        p1.translater(3, -1);
        System.out.println("p1 après translation : " + p1);
    }
}
