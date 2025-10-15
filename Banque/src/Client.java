public class Client {

    private String nom, prenom;
    private Compte compteClient;


    public Client(String nom, String prenom, Compte compteClient) {
        this.nom = nom;
        this.prenom = prenom;
        this.compteClient = compteClient;
    }

    public Compte getCompteClient() {
        return compteClient;
    }

    public void affiche() {
        System.out.println("Client : " + nom + " " + prenom);
        compteClient.affiche();
    }

    public void operationBancaire(int numero, float montant) {
        if (compteClient.verif(numero)) {
            compteClient.setSolde(montant);
        } else {
            System.out.println("Numéro de Compte incorrect !");
        }
    }

    public void operationBancaire(float montant) {
        compteClient.setSolde(montant);
    }
}
