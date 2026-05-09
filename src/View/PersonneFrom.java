package View;
import javax.swing.*;
import java.applet.Applet;
import java.awt.*;

import static java.awt.AWTEventMulticaster.add;

public class PersonneFrom {
    public static void main(String[] args) {
// Créer une nouvelle fenêtre
        JFrame jf=new JFrame("Titre");
//Créer les composants graphiques
        JLabel l=new JLabel("Nom:");
        l = new JLabel("Nom:");
        JTextField t=new JTextField(12);
        JButton b=new JButton("OK");
//Définir une technique de mise en page
        jf.setLayout(new FlowLayout());
//Ajouter les composants à la fenêtre
        jf.add(l);jf.add(t);jf.add(b);
//Définir les dimensions de la fenêtre
        jf.setBounds(10, 10, 400, 400);
//Afficher la fenêtre
        jf.setVisible(true);
    }
    import java.applet.Applet;
import java.awt.*;
    public class FirstApplet extends Applet {
        public void init(){
            add(new Label("Nom:"));
            add(new TextField(12));
            add(new List());
            add(new Button("OK"));
        }
        public void paint(Graphics g) {
            g.drawRect(2, 2, 400, 300);
            g.drawRect(2, 2, 400, 300);
        }
    }

}
