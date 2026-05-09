package entites;

import java.util.Date;
public class CompteEpargne extends Compte{
    private float taux;

    public CompteEpargne(int code, float solde, int nbComptes, Date createDte, Date updateDte) {
       super(code, solde, nbComptes, createDte, updateDte);
        this.taux = taux;
    }



    public void CalculInteret(float Interet){
        Interet= solde * taux/360;
        solde+=Interet;
    }

    public String toString() {
        return ("CompteEpargne{}"+super.toString()+"Interet="+taux);
    }
}
