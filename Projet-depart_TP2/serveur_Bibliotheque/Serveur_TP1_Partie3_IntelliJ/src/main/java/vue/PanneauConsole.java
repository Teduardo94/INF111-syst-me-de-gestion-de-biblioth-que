package vue;

import gestionnaireBibliotheque.GestionnaireBibliotheque;
import observer.Observable;
import observer.Observateur;

import javax.swing.*;
import java.awt.*;

public class PanneauConsole extends JPanel implements Observateur {
    private JTextArea console;
    private final GestionnaireBibliotheque gestionnaireBibliotheque;

    public PanneauConsole(GestionnaireBibliotheque gestionnaireBibliotheque) {
        this.gestionnaireBibliotheque = gestionnaireBibliotheque;

        console = new JTextArea(10, 60);
        console.setEditable(false);
        console.setBackground(Color.BLACK);
        console.setForeground(Color.GREEN);

        setLayout(new BorderLayout());
        add(new JScrollPane(console), BorderLayout.CENTER);

        ajouterMessage(gestionnaireBibliotheque.getDernierMessageActivite());
        gestionnaireBibliotheque.ajouterObservateur(this);
    }

    public void ajouterMessage(String message) {
        console.append(message + "\n");
    }

    @Override
    public void seMettreAJour(Observable observable) {
        ajouterMessage(gestionnaireBibliotheque.getDernierMessageActivite());
    }
}