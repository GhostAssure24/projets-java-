package entites;

import java.util.Date;

public class ComptePayant extends Compte {

    public ComptePayant(int code, float solde, int nbComptes, Date createDte, Date updateDte) {

        super(code, solde, nbComptes, createDte, updateDte);
    }

    @Override
    public String toString() {
        return super.toString();
    }




    public void verser(float mt) {
        super.verser(mt);
    }

    public void retirer(float mt) {
        super.retirer(mt);
    }
}