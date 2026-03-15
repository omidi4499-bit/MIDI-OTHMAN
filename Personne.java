
public class Personne {
    String CIN;   
    String nom;    
    String prenom; 
    String email;  
    int age;       

    //initialisation 
    public void initialiser(String cin, String n, String p, String e, int a) {
        this.CIN = cin;
        this.nom = n;
        this.prenom = p;
        this.email = e;
        this.age = a;
    }

    //affichage
    public void afficherPersonne() {
        System.out.println("CIN: " + CIN + ", Nom: " + nom + ", Prénom: " + prenom + 
                           ", Email: " + email + ", Age: " + age);
    }
}

