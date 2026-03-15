public class MainExerce2 {
    public static void main(String[] args) {
        // Création de l'objet Point
        Point p1 = new Point();

        // 1. Initialisation (Nom: 'A', Abscisse: 10.5)
        p1.initialiser('A', 10.5);
        
        System.out.println("--- État Initial ---");
        p1.affiche();

        // 2. Déplacement (Translation de 5.0)
        double deplacement = 5.0;
        p1.translate(deplacement);

        System.out.println("\n--- Après translation de " + deplacement + " ---");
        p1.affiche();
        
        // Utilisation de la deuxième fonction initialiser
        Point p2 = new Point();
        p2.initialiser(p1); 
        System.out.println("\n--- Nouveau Point p2 (copie de p1) ---");
        p2.affiche();
    }
}

class Point {
    private char nom;
    private double abscisse;

    // 1. Fonction initialiser avec nom et abscisse
    public void initialiser(char nom, double abscisse) {
        this.nom = nom;
        this.abscisse = abscisse;
    }

    // 2. Deuxième fonction initialiser recevant un objet de type Point (Surcharge)
    public void initialiser(Point autre) {
        this.nom = autre.nom;
        this.abscisse = autre.abscisse;
    }

    // 3. Méthode affiche
    public void affiche() {
        System.out.println("Point " + nom + " : abscisse = " + abscisse);
    }

    // 4. Méthode translate
    public void translate(double valeur) {
        this.abscisse += valeur;
    }
}