public class MainExercice3 {
    public static void main(String[] args) {
        
        
        Point p = new Point("Origine", 12.5);

        // Affichage initial
        System.out.println("--- État initial ---");
        p.affiche();

        // Déplacement du point (translation)
        double deplacement = 4.5;
        p.translate(deplacement);

        // Affichage après déplacement
        System.out.println("\n--- Après déplacement de " + deplacement + " ---");
        p.affiche();
    }
}

class Point {
    private String nom;
    private double abscisse;

 
    public Point(String nom, double abscisse) {
        this.nom = nom;
        this.abscisse = abscisse;
    }

    // Méthode affiche
    public void affiche() {
        System.out.println("Point " + nom + " : abscisse = " + abscisse);
    }

    // Méthode translate
    public void translate(double valeur) {
        this.abscisse += valeur;
    }
}