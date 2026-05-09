package entites;
import java.util.Date;

public class Personne {
    private int id;
    private String nom;
    private String prenom;
    private int  age;
    private String phone;
    private Date dateNaissance;
    private Date updateDate;

    public Personne(int id, String nom, String prenom, int age, String phone, Date dateNaissance, Date updateDate) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.age = age;
        this.phone = phone;
        this.dateNaissance = dateNaissance;
        this.updateDate = updateDate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Date getDateNaissance() {
        return dateNaissance;
    }

    public void setDateNaissance(Date dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    public Date getUpdateDate() {
        return updateDate;
    }

    public void setUpdateDate(Date updateDate) {
        this.updateDate = updateDate;
    }
}
