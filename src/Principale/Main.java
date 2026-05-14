package Principale;

import entites.CompteEpargne;
import entites.ComptePayant;
import entites.CompteSimple;
import entites.Personne;

import java.util.Date;

public class Main {
    public static void main(String[] args) {

        CompteSimple CS1 = new CompteSimple(1, 15000, 1, new Date(), new Date());
        CompteSimple CS2 = new CompteSimple(2, 20000, 1, new Date(), new Date());
        CompteSimple CS3 = new CompteSimple(3, 10000, 1, new Date(), new Date());
        CompteSimple CS4 = new CompteSimple(4, 24000, 1, new Date(), new Date());
        CompteSimple CS5 = new CompteSimple(5, 25000, 1, new Date(), new Date());
        System.out.println(CS1);
        System.out.println(CS2);
        System.out.println(CS3);
        System.out.println(CS4);
        System.out.println(CS5);

        CompteEpargne CE1 = new CompteEpargne(1, 200000, 2, new Date(), new Date());
        CompteEpargne CE2 = new CompteEpargne(2, 250000, 3, new Date(), new Date());
        CompteEpargne CE3 = new CompteEpargne(3, 300000, 3, new Date(), new Date());
        CompteEpargne CE4 = new CompteEpargne(4, 150000, 2, new Date(), new Date());
        CompteEpargne CE5 = new CompteEpargne(5, 500000, 2, new Date(), new Date());
        System.out.println(CE1);
        System.out.println(CE2);
        System.out.println(CE3);
        System.out.println(CE4);
        System.out.println(CE5);

        ComptePayant CP1 = new ComptePayant(1, 280000, 1, new Date(), new Date());
        ComptePayant CP2 = new ComptePayant(2, 350000, 1, new Date(), new Date());
        ComptePayant CP3 = new ComptePayant(3, 120000, 1, new Date(), new Date());
        ComptePayant CP4 = new ComptePayant(4, 400000, 1, new Date(), new Date());
        ComptePayant CP5 = new ComptePayant(5, 280000, 1, new Date(), new Date());
        System.out.println(CP1);
        System.out.println(CP2);
        System.out.println(CP3);
        System.out.println(CP4);
        System.out.println(CP5);




        Personne p1 = new Personne(1, "Bassoum", "Amadou", 20, "77039797", new Date(), new Date());
        Personne p2 = new Personne(2, "Bassoum", "Ibrahim", 20, "94184125", new Date(), new Date());
        Personne p3 = new Personne(3, "Bocoun", "Adama", 24, "32324334", new Date(), new Date());
        Personne p4 = new Personne(4, "Diallo", "Amadou", 20, "903282829", new Date(), new Date());
        Personne p5 = new Personne(5, "Lah", "Mahamadou", 30, "64838293", new Date(), new Date());


    }
}