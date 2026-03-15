
class Livre {
    private String titre, auteur;
    private int nbPages;
    private double prix;
    private boolean prixFixe = false; 

    // Constructeur 1 : titre, auteur, nombre de pages
    public Livre(String titre, String auteur, int nbPages) {
        this.titre = titre;
        this.auteur = auteur;
        this.nbPages = nbPages;
        this.prix = -1;
    }

    // Constructeur 2 : avec prix en plus
    public Livre(String titre, String auteur, int nbPages, double prix) {
        this(titre, auteur, nbPages);
        this.setPrix(prix); // Utilise setPrix pour activer le verrouillage prixFixe
    }

    // Méthodes d'accès (getters)
    public String getTitre() { return titre; }
    public String getAuteur() { return auteur; }
    public int getNbPages() { return nbPages; }
    public double getPrix() { return prix; }

    // Méthodes d'altération (setters)
    public void setTitre(String titre) { this.titre = titre; }
    public void setAuteur(String auteur) { this.auteur = auteur; }
    public void setNbPages(int nbPages) { this.nbPages = nbPages; }

    // Règle spécifique pour le prix
    public void setPrix(double prix) {
        if (!prixFixe) {
            this.prix = prix;
            this.prixFixe = true; // Le prix est maintenant bloqué
        } else {
            System.out.println("Erreur : Le prix a déjà été fixé et ne peut plus être modifié.");
        }
    }

    // Vérifier si le prix est déjà fixé
    public boolean isPrixFixe() {
        return prixFixe;
    }

    // Description du livre
    public String toString() {
        String affichagePrix = (prix == -1) ? "Prix pas encore donné" : prix + " DH";
        return titre + " de " + auteur + ", " + nbPages + " pages. [Prix : " + affichagePrix + "]";
    }

    // Comparaison sur le nombre de pages
    public int compare(Livre autre) {
        if (this.nbPages == autre.nbPages) return 0;
        if (this.nbPages > autre.nbPages) return 1;
        return -1;
    }
}

// CLASSE ETAGERE 
class Etagere {
    private Livre[] livres;
    private int nbLivresMax;
    private int nbLivresActuels;

    // Constructeur avec capacité
    public Etagere(int n) {
        this.nbLivresMax = n;
        this.livres = new Livre[n];
        this.nbLivresActuels = 0;
    }

    // Nombre max et nombre actuel
    public int getNbLivresMax() { return nbLivresMax; }
    public int getNbLivresActuels() { return nbLivresActuels; }

    // Ajouter un livre à la fin
    public void ajouter(Livre l) {
        if (nbLivresActuels < nbLivresMax) {
            livres[nbLivresActuels] = l;
            nbLivresActuels++;
        } else {
            System.out.println("Impossible d'ajouter : l'étagère est pleine.");
        }
    }

    // Récupérer un livre par position (1 à n)
    public Livre getLivre(int position) {
        if (position >= 1 && position <= nbLivresActuels) {
            return livres[position - 1]; // Position 1 = Index 0
        }
        return null;
    }

    // Chercher un livre par titre et auteur
    public int chercher(String titre, String auteur) {
        for (int i = 0; i < nbLivresActuels; i++) {
            if (livres[i].getTitre().equalsIgnoreCase(titre) && 
                livres[i].getAuteur().equalsIgnoreCase(auteur)) {
                return i + 1; // Retourne la position (index + 1)
            }
        }
        return 0; 
    }

    // Supprimer le dernier livre (exemple de suppression simple)
    public void supprimerDernier() {
        if (nbLivresActuels > 0) {
            livres[nbLivresActuels - 1] = null;
            nbLivresActuels--;
        }
    }
}

//  CLASSE DE TEST
public class MainExercice4 {
    public static void main(String[] args) {
        Livre l1 = new Livre("L'Étranger", "Camus", 150);
        Livre l2 = new Livre("1984", "Orwell", 320, 15.5);

        Etagere monEtagere = new Etagere(3);
        monEtagere.ajouter(l1);
        monEtagere.ajouter(l2);

        System.out.println(l1.toString());
        l1.setPrix(10.0); // Fixe le prix
        l1.setPrix(20.0); // Affiche une erreur

        System.out.println("Position de 1984 : " + monEtagere.chercher("1984", "Orwell"));
    }
}
