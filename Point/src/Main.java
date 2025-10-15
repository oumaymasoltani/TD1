import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Point p1 = new Point(1, 2);
        Point p2 = new Point(4, 6);

        Segment s = new Segment(p1, p2);

        System.out.println("Segment initial : ");
        s.Afficher();
        System.out.print("\nDonner le déplacement selon l'axe des abscisses : ");
        float dx = sc.nextFloat();
        s.Deplacer_Abs(dx);
        System.out.print("Donner le déplacement selon l'axe des ordonnées : ");
        float dy = sc.nextFloat();
        s.Deplacer_Ord(dy);
        System.out.println("\nAprès déplacement : ");
        s.Afficher();

        sc.close();

    }
}