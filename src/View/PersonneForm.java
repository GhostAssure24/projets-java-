package View;

import javax.swing.*;
import java.awt.*;

public class PersonneForm {
    public static void main(String[] args) {
        // 1. Créer la fenêtre
        JFrame jf = new JFrame("Banque Intec - Enregistrement");
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jf.setSize(400, 450);
        jf.setLayout(new BorderLayout(10, 10)); // Structure principale

        // 2. Panneau du formulaire (Grille de 7 lignes, 2 colonnes)
        JPanel panelForm = new JPanel(new GridLayout(7, 2, 10, 10));
        panelForm.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JTextField texteNom = new JTextField();
        JTextField textePrenom = new JTextField();
        JTextField texteAdresse = new JTextField();
        JTextField textePhone = new JTextField();
        JTextField texteCreate = new JTextField();
        JTextField texteUpdate = new JTextField();

        // Ajout des composants au panneau
        panelForm.add(new JLabel("Nom :")); panelForm.add(texteNom);
        panelForm.add(new JLabel("Prénom :")); panelForm.add(textePrenom);
        panelForm.add(new JLabel("Adresse :")); panelForm.add(texteAdresse);
        panelForm.add(new JLabel("Téléphone :")); panelForm.add(textePhone);
        panelForm.add(new JLabel("Date Création :")); panelForm.add(texteCreate);
        panelForm.add(new JLabel("Date Update :")); panelForm.add(texteUpdate);

        // 3. Panneau pour le bouton
        JPanel panelBouton = new JPanel();
        JButton btnEnregistrer = new JButton("Enregistrer le Client");
        panelBouton.add(btnEnregistrer);;

        // 4. Assemblage
        jf.add(panelForm, BorderLayout.CENTER);
        jf.add(panelBouton, BorderLayout.SOUTH);

        jf.setLocationRelativeTo(null); // Centrer l'affichage
        jf.setVisible(true);
    }
}