public class Rectangle {

    double x,y, longueur,largeur;

    public Rectangle() {
        this.x = 0;
        this.y = 0;
        this.longueur = 0;
        this.largeur = 0;
    }

    public Rectangle(double x, double y, double longueur, double largeur) {
        this.x = x;
        this.y = y;
        this.longueur = longueur;
        this.largeur = largeur;
    }

    public double perimetre() {
        return 2 * (longueur + largeur);
    }

    public double surface() {
        return longueur * largeur;
    }

    public void translate(double dx, double dy) {
        this.x += dx;
        this.y += dy;
    }

    public boolean contient(Rectangle r) {
        return (r.x >= this.x &&
                r.y >= this.y &&
                r.x + r.longueur <= this.x + this.longueur &&
                r.y + r.largeur <= this.y + this.largeur);
    }

    public boolean egal(Rectangle r) {
        return (this.x == r.x &&
                this.y == r.y &&
                this.longueur == r.longueur &&
                this.largeur == r.largeur);
    }

    public void afficher() {
        System.out.println("Rectangle à (" + x + ", " + y +
                "), longueur = " + longueur +
                ", largeur = " + largeur);
    }
}
