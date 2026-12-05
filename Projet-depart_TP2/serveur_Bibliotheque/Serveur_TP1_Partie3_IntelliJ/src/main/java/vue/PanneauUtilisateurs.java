package vue;

import gestionnaireBibliotheque.GestionnaireBibliotheque;
import gestionnaireBibliotheque.Utilisateur;
import observer.Observable;
import observer.Observateur;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseListener;
import java.util.*;
import java.util.List;

public class PanneauUtilisateurs extends JPanel implements Observateur {
    private final GestionnaireBibliotheque gestionnaireBibliotheque;
    private ComposantTable tableUtilisateurs;
    private List<Utilisateur> utilisateursAffiches;

    public PanneauUtilisateurs(GestionnaireBibliotheque gestionnaireBibliotheque) {
        this.gestionnaireBibliotheque = gestionnaireBibliotheque;
        this.utilisateursAffiches = new ArrayList<>();
        tableUtilisateurs = new ComposantTable("Liste des utilisateurs", 350, 300,
                new String[]{"Id", "Nom", "Type", "Authentifié"});
        setLayout(new BorderLayout());
        add(tableUtilisateurs, BorderLayout.CENTER);
        rafraichir();
        gestionnaireBibliotheque.ajouterObservateur(this);
    }

    private void rafraichir() {
        utilisateursAffiches = new ArrayList<>(gestionnaireBibliotheque.getUtilisateurs().values());
        List<Integer> ids = new ArrayList<>(gestionnaireBibliotheque.getUtilisateurs().keySet());
        Collections.sort(ids);

        utilisateursAffiches = new ArrayList<>();
        for (Integer id : ids) {
            utilisateursAffiches.add(gestionnaireBibliotheque.getUtilisateurs().get(id));
        }
        Vector<Vector<String>> donnees = new Vector<>();
        for (Utilisateur utilisateur : utilisateursAffiches) {
            boolean authentifie = gestionnaireBibliotheque.getUtilisateursAuthentifies()
                    .containsValue(utilisateur);
            Vector<String> ligne = new Vector<>();
            ligne.add(String.valueOf(utilisateur.getId()));
            ligne.add(utilisateur.getNom());
            ligne.add(utilisateur.getTypeUtilisateur().toString());
            if (authentifie) {
                ligne.add("Oui");
            } else {
                ligne.add("Non");
            }
            donnees.add(ligne);
        }
        tableUtilisateurs.mettreAJour(donnees);
    }

    public void enregistrerEcouteur(MouseListener ml) {
        tableUtilisateurs.enregistrerEcouteur(ml);
    }

    public int getLigneSelectionnee() {
        return tableUtilisateurs.ligneSelectionnee();
    }

    public Utilisateur getUtilisateurA(int ligne) {
        if (ligne < 0 || ligne >= utilisateursAffiches.size()) {
            return null;
        }
        return utilisateursAffiches.get(ligne);
    }

    public GestionnaireBibliotheque getGestionnaireBibliotheque() {
        return gestionnaireBibliotheque;
    }

    @Override
    public void seMettreAJour(Observable observable) {
        rafraichir();
    }

}
