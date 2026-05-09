package entites;

import java.util.Date;

public class CompteSimple extends Compte {
    private float decouvert;


    public CompteSimple(int code, float solde, int nbComptes, Date createDte, Date uptadeDte, float decouvert) {
        super(code, solde, nbComptes, createDte, uptadeDte);
        this.decouvert = decouvert;
    }

    public CompteSimple(int code, int solde, int nbComptes, Date createDte, Date uptadeDte) {
    }

    public void verser(float mt) {
        super.verser(mt);
    }


    public void retirer(float mt) {
        super.retirer(mt);
    }

    @Override
    public String toString() {
        return super.toString();
    }

}