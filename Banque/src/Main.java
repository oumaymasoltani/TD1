import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        Compte cpt = new Compte(12345, 500.0f);


        Client cl = new Client("Oumayma", "Soltani", cpt);


        System.out.print("Entrer le numéro de compte : ");
        int num = sc.nextInt();
        System.out.print("Entrer le montant à déposer (+) ou retirer (-) : ");
        float montant = sc.nextFloat();

        cl.operationBancaire(num, montant);


        System.out.println("\n--- Nouveau solde ---");
        System.out.println("Solde actuel : " + cl.getCompteClient().getSolde() + " DT");


        System.out.print("\nEntrer le montant à retirer (négatif) ou déposer (positif) : ");
        float montant2 = sc.nextFloat();
        cl.operationBancaire(montant2);


        System.out.println("\n--- Informations du client ---");
        cl.affiche();

        sc.close();

    }
}