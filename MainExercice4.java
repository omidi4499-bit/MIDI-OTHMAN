// --- CLASSE LIVRE ---
class Livre {
    private String titre;
    private String auteur;
    private int nbPages;
    private double prix;
    private boolean prixFixe;

    // Constructeur 1 
    public Livre(String titre, String auteur, int nbPages) {
        this.titre = titre;
        this.auteur = auteur;
        this.nbPages = nbPages;
        this.prix = -1; // Indique que le prix n'est pas donné
        this.prixFixe = false;
    }

    // Constructeur 2 : avec le prix
    public Livre(String titre, String auteur, int nbPages, double prix) {
        this.titre = titre;
        this.auteur = auteur;
        this.nbPages = nbPages;
        this.prix = prix;
        this.prixFixe = true; // Le prix est fixé dès le départ
    }

    // Getters et Setters
    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    public String getAuteur() { return auteur; }
    public void setAuteur(String auteur) { this.auteur = auteur; }

    public int getNbPages() { return nbPages; }
    public void setNbPages(int nbPages) { this.nbPages = nbPages; }

    public double getPrix() { return prix; }

    // Setter spécial pour le prix avec vérification
    public void setPrix(double prix) {
        if (!prixFixe) {
            this.prix = prix;
            this.prixFixe = true;
        } else {
            System.out.println("Erreur : Le prix de ce livre est déjà fixé et ne peut être modifié.");
        }
    }

    // Méthode prixFixe()
    public boolean estPrixFixe() {
        return prixFixe;
    }

    // Méthode compare
    public int compare(Livre autre) {
        if (this.nbPages == autre.nbPages) return 0;
        if (this.nbPages > autre.nbPages) return 1;
        return -1;
    }

    @Override
    public String toString() {
        String affichagePrix = (prix == -1) ? "Prix pas encore donné" : prix + " €";
        return "Livre: " + titre + " | Auteur: " + auteur + " | Pages: " + nbPages + " | Prix: " + affichagePrix;
    }
}

// --- CLASSE ETAGERE ---
class Etagere {
    private Livre[] livres;
    private int nbLivresActuel;

    public Etagere(int capacite) {
        this.livres = new Livre[capacite];
        this.nbLivresActuel = 0;
    }

    // Ajouter un livre (méthode utilitaire pour tester)
    public void ajouterLivre(Livre l) {
        if (nbLivresActuel < livres.length) {
            livres[nbLivresActuel] = l;
            nbLivresActuel++;
        } else {
            System.out.println("L'étagère est pleine !");
        }
    }

    public int getCapacite() {
        return livres.length;
    }

    public int getNombreDeLivres() {
        return nbLivresActuel;
    }
}


public class MainExercice4 {
    public static void main(String[] args) {
        // Test de la classe Livre
        Livre l1 = new Livre("L'Étranger", "Camus", 150);
        Livre l2 = new Livre("Le Petit Prince", "Saint-Exupéry", 90, 10.5);

        System.out.println(l1.toString());
        System.out.println(l2.toString());

        // Test modification prix
        System.out.println("\nTentative de modif prix de l2...");
        l2.setPrix(15.0); // Doit afficher une erreur

        // Test comparaison
        System.out.println("\nComparaison l1 et l2 : " + l1.compare(l2));

        // Test Etagere
        Etagere monEtagere = new Etagere(5);
        monEtagere.ajouterLivre(l1);
        monEtagere.ajouterLivre(l2);

        System.out.println("\nEtagère : Capacité = " + monEtagere.getCapacite());
        System.out.println("Etagère : Nombre de livres = " + monEtagere.getNombreDeLivres());
    }
}