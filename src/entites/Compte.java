package entites;

import java.util.Date;
        public  class Compte {
            public int code;
            protected float solde;
            public int nbComptes;
            public Date createDte;
            public Date uptadeDte;

            public Compte() {
            }

            public Compte(int code, float solde, int nbComptes, Date createDte, Date uptadeDte) {
                this.code = code;
                this.solde = solde;
                this.nbComptes = nbComptes;
                this.createDte = createDte;
                this.uptadeDte = uptadeDte;
            }

            public String toString() {
                return "Compte{" +
                        "code=" + code +
                        ", solde=" + solde +
                        ", nbComptes=" + nbComptes +
                        ", createDte=" + createDte +
                        ", uptadeDte=" + uptadeDte +
                        '}';
            }

            public void verser(float mt) {

            }

            protected void retirer(float mt) {
            }
        }
