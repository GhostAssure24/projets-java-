package entites;
import java.util.Date;

        
        ;public class Emprunt {
            private Date date_Emprunt;
            private Livre livre;
            private Lecteur lecteur;
            private int delai;
            private int nbLivret;

    public Emprunt(Date date_Emprunt, Livre livre, Lecteur lecteur, int delai, int nbLivret) {
        this.date_Emprunt = date_Emprunt;
        this.livre = livre;
        this.lecteur = lecteur;
        this.delai = delai;
        this.nbLivret = nbLivret;
    }

    
    public void affiche() {
        System.out.println();
        String s = "Emprunt{" +
                "date_Emprunt=" + date_Emprunt +
                ", livre=" + livre +
                ", lecteur=" + lecteur +
                ", delai=" + delai +
                ", nbLivret=" + nbLivret +
                '}';
        System.out.println(s);

    }
}
