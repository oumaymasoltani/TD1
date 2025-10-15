public class Point {

    float abscisse, ordonnee;

    Point() {
        abscisse = 0;
        ordonnee = 0;
    }
    Point(float x, float y) {
        abscisse = x;
        ordonnee = y;
    }
    void Afficher() {
        System.out.println("(" + abscisse + ", " + ordonnee + ")");
    }
    void Deplacer(float x, float y) {
        abscisse = x;
        ordonnee = y;
    }
    float getAbscisse() {
        return abscisse;
    }
    float getOrdonnee() {
        return ordonnee;
    }
    boolean Coincide(Point p) {
        return (this.abscisse == p.abscisse && this.ordonnee == p.ordonnee);
    }
}
