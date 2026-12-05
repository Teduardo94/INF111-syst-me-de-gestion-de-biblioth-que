package vue;

import gestionnaireBibliotheque.GestionnaireBibliotheque;
import gestionnaireBibliotheque.Livre;
import observer.Observable;
import observer.Observateur;

import javax.swing.*;
import java.awt.*;
import java.util.Vector;

public class PanneauLivres extends JPanel implements Observateur {
    private final GestionnaireBibliotheque gestionnaireBibliotheque;
    private ComposantTable tableLivres;

    public PanneauLivres(GestionnaireBibliotheque gestionnaireBibliotheque) {
        this.gestionnaireBibliotheque = gestionnaireBibliotheque;
        tableLivres = new ComposantTable("Liste des livres", 500, 300,
                new String[]{"Id", "Titre", "Auteur", "Catégorie", "Statut"});

        setLayout(new BorderLayout());
        add(tableLivres, BorderLayout.CENTER);

        rafraichir();
        gestionnaireBibliotheque.ajouterObservateur(this);
    }

    private void rafraichir() {
        Vector<Vector<String>> donnees = new Vector<>();
        for (Livre livre : gestionnaireBibliotheque.getLivres()) {
            Vector<String> ligne = new Vector<>();
            ligne.add(String.valueOf(livre.getId()));
            ligne.add(livre.getTitre());
            ligne.add(livre.getAuteur());
            ligne.add(livre.getCategorie());
            ligne.add(livre.getStatut().toString());
            donnees.add(ligne);
        }
        tableLivres.mettreAJour(donnees);
    }

    @Override
    public void seMettreAJour(Observable observable) {
        rafraichir();
    }
}
