package entites;
import java.util.Date;

public class Personne {
    private int id;
    private String nom;
    private String prenom;
    private int age;
    private String phone;
    private Date dateNaissance;
    private Date updateDate;

    // C'est ici qu'on fait le lien :
    private Compte monCompte;

    public Personne(int id, String nom, String prenom, int age, String phone, Date dateNaissance, Date updateDate) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.age = age;
        this.phone = phone;
        this.dateNaissance = dateNaissance;
        this.updateDate = updateDate;
    }

    // On ajoute un Getter et un Setter pour le compte
    public Compte getMonCompte() {
        return monCompte;
    }

    public void setMonCompte(Compte monCompte) {
        this.monCompte = monCompte;
    }

    public String getNom() {
        return null;
    }


    // ... tes autres getters et setters ...
}