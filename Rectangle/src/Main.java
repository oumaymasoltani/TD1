import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Rectangle r1 = new Rectangle(0, 0, 5, 3);
        Rectangle r2 = new Rectangle(1, 1, 2, 1);

        System.out.println("=== Rectangle 1 ===");
        r1.afficher();
        System.out.println("Périmètre : " + r1.perimetre());
        System.out.println("Surface : " + r1.surface());

        System.out.println("\n=== Rectangle 2 ===");
        r2.afficher();

        if (r1.contient(r2))
            System.out.println("\nLe rectangle r2 est contenu dans r1.");
        else
            System.out.println("\nLe rectangle r2 n'est pas contenu dans r1.");

        System.out.print("\nEntrer dx : ");
        double dx = sc.nextDouble();
        System.out.print("Entrer dy : ");
        double dy = sc.nextDouble();

        r1.translate(dx, dy);
        System.out.println("\nAprès translation : ");
        r1.afficher();

        if (r1.egal(r2))
            System.out.println("Les deux rectangles sont égaux.");
        else
            System.out.println("Les deux rectangles sont différents.");

        sc.close();

    }
}