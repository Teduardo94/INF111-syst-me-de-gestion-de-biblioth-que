package vue;

import controleur.EcouteurListeUtilisateurs;
import controleur.EcouteurMenuApplication;
import gestionnaireBibliotheque.GestionnaireBibliotheque;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MiniServeurBibliothequeUI extends JFrame {
    private final GestionnaireBibliotheque gestionnaireBibliotheque;
    private PanneauUtilisateurs panneauUtilisateurs;
    private PanneauLivres panneauLivres;
    private PanneauConsole panneauConsole;

    public MiniServeurBibliothequeUI(GestionnaireBibliotheque gestionnaireBibliotheque) {
        super("Gestionnaire de bibliothèque");
        this.gestionnaireBibliotheque = gestionnaireBibliotheque;

        panneauUtilisateurs = new PanneauUtilisateurs(gestionnaireBibliotheque);
        panneauLivres = new PanneauLivres(gestionnaireBibliotheque);
        panneauConsole = new PanneauConsole(gestionnaireBibliotheque);

        creerMenu();
        organiserComposants();

        panneauUtilisateurs.enregistrerEcouteur(new EcouteurListeUtilisateurs(this, panneauUtilisateurs, gestionnaireBibliotheque));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
    }


    private void creerMenu() {
        EcouteurMenuApplication ecouteurMenu = new EcouteurMenuApplication(this, gestionnaireBibliotheque);

        JMenuItem itemAjouterLivre = new JMenuItem("Ajouter un livre");
        itemAjouterLivre.setActionCommand(EcouteurMenuApplication.ACTION_AJOUTER_LIVRE);
        itemAjouterLivre.addActionListener(ecouteurMenu);

        JMenuItem itemStatistiques = new JMenuItem("Afficher les statistiques");
        itemStatistiques.setActionCommand(EcouteurMenuApplication.ACTION_STATISTIQUES);
        itemStatistiques.addActionListener(ecouteurMenu);

        JMenuItem itemQuitter = new JMenuItem("Quitter l'application");
        itemQuitter.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        JMenu menuApplication = new JMenu("Application");
        menuApplication.add(itemAjouterLivre);
        menuApplication.add(itemStatistiques);
        menuApplication.addSeparator();
        menuApplication.add(itemQuitter);

        JMenuBar barreMenu = new JMenuBar();
        barreMenu.add(menuApplication);
        setJMenuBar(barreMenu);
    }


    private void organiserComposants() {
        JPanel panneauListes = new JPanel(new GridLayout(1, 2));
        panneauListes.add(panneauUtilisateurs);
        panneauListes.add(panneauLivres);

        setLayout(new BorderLayout());
        add(panneauListes, BorderLayout.CENTER);
        add(panneauConsole, BorderLayout.SOUTH);
    }
}