public class Segment {

    Point extrGauche,extrDroit;

    public Segment(Point extrGauche, Point extrDroit) {
        this.extrGauche = extrGauche;
        this.extrDroit = extrDroit;
    }
    void Deplacer_Abs(float dx) {
        extrGauche.abscisse += dx;
        extrDroit.abscisse += dx;
    }
    void Deplacer_Ord(float dy) {
        extrGauche.ordonnee += dy;
        extrDroit.ordonnee += dy;
    }
    double Longueur() {
        return Math.sqrt(
                Math.pow(extrDroit.abscisse - extrGauche.abscisse, 2) +
                        Math.pow(extrDroit.ordonnee - extrGauche.ordonnee, 2)
        );
    }
    void Afficher() {
        System.out.println("Extrémité gauche : ");
        extrGauche.Afficher();
        System.out.println("Extrémité droite : ");
        extrDroit.Afficher();
        System.out.println("Longueur du segment = " + Longueur());
    }
}
