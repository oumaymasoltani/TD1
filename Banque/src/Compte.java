public class Compte {

    private int num;
    private float solde;

    public Compte(int num, float solde) {
        this.num = num;
        this.solde = solde;
    }

    public void setSolde(float montant) {
        if (montant > 0) {
            solde += montant;
            System.out.println("Versement de " + montant + " effectué.");
        } else if (montant < 0) {
            if (solde + montant >= 0) {
                solde += montant;
                System.out.println("Retrait de " + (-montant) + " effectué.");
            } else {
                System.out.println("Solde insuffisant pour le retrait !");
            }
        } else {
            System.out.println("Aucune opération effectuée.");
        }
    }


    public float getSolde() {
        return solde;
    }


    public boolean verif(int numero) {
        return this.num == numero;
    }

    public void affiche() {
        System.out.println("Numéro de compte : " + num + " | Solde : " + solde + " DT");
    }

}
