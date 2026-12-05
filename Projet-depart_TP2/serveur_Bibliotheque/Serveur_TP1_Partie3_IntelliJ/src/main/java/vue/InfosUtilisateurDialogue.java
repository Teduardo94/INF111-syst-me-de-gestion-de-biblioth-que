package vue;

import gestionnaireBibliotheque.Emprunt;
import gestionnaireBibliotheque.GestionnaireBibliotheque;
import gestionnaireBibliotheque.Reservation;
import gestionnaireBibliotheque.Utilisateur;
import observer.Observable;
import observer.Observateur;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Vector;

public class InfosUtilisateurDialogue extends JDialog implements Observateur {
    private final GestionnaireBibliotheque gestionnaireBibliotheque;
    private final int idUtilisateur;
    private ComposantTable grilleEmpruntsEnCours;
    private ComposantTable grilleEmpruntsTermines;
    private ComposantTable grilleReservations;
    private JLabel labelId;
    private JLabel labelNom;
    private JLabel labelType;

    public InfosUtilisateurDialogue(JFrame parent, GestionnaireBibliotheque gestionnaireBibliotheque,
                                    int idUtilisateur) {
        super(parent, "Informations utilisateur");
        this.gestionnaireBibliotheque = gestionnaireBibliotheque;
        this.idUtilisateur = idUtilisateur;

        labelId = new JLabel();
        labelNom = new JLabel();
        labelType = new JLabel();
        JPanel panneauInfos = new JPanel(new GridLayout(3, 1));
        panneauInfos.add(labelId);
        panneauInfos.add(labelNom);
        panneauInfos.add(labelType);

        grilleEmpruntsEnCours = new ComposantTable("Emprunts en cours", 300, 300,
                new String[]{"Id", "Livre", "Jour", "Retour", "Statut"});
        grilleEmpruntsTermines = new ComposantTable("Emprunts terminés", 300, 300,
                new String[]{"Id", "Livre", "Jour retour", "Statut"});
        grilleReservations = new ComposantTable("Réservations", 300, 300,
                new String[]{"Id", "Livre", "Statut"});
        JPanel panneauTables = new JPanel(new GridLayout(1, 3));
        panneauTables.add(grilleEmpruntsEnCours);
        panneauTables.add(grilleEmpruntsTermines);
        panneauTables.add(grilleReservations);

        JButton boutonFermer = new JButton("Fermer");
        boutonFermer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        JPanel panneauBouton = new JPanel();
        panneauBouton.add(boutonFermer);

        setLayout(new BorderLayout());
        add(panneauInfos, BorderLayout.WEST);
        add(panneauTables, BorderLayout.CENTER);
        add(panneauBouton, BorderLayout.SOUTH);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        mettreAJourInformations();
        gestionnaireBibliotheque.ajouterObservateur(this);
        pack();
    }

    private void mettreAJourInformations() {
        Utilisateur utilisateur = gestionnaireBibliotheque.getUtilisateurs().get(idUtilisateur);
        if (utilisateur == null) {
            return;
        }

        labelId.setText("Id : " + utilisateur.getId());
        labelNom.setText("Nom : " + utilisateur.getNom());
        labelType.setText("Type : " + utilisateur.getTypeUtilisateur());

        Vector<Vector<String>> enCours = new Vector<>();
        for (Emprunt emprunt : utilisateur.getEmpruntsEnCours()) {
            Vector<String> ligne = new Vector<>();
            ligne.add(String.valueOf(emprunt.getId()));
            ligne.add(emprunt.getLivre().getTitre());
            ligne.add(String.valueOf(emprunt.getJourEmprunt()));
            ligne.add(String.valueOf(emprunt.getJourRetourPrevu()));
            ligne.add(emprunt.getStatut().toString());
            enCours.add(ligne);
        }
        grilleEmpruntsEnCours.mettreAJour(enCours);

        Vector<Vector<String>> termines = new Vector<>();
        for (Emprunt emprunt : utilisateur.getEmpruntsTermines()) {
            Vector<String> ligne = new Vector<>();
            ligne.add(String.valueOf(emprunt.getId()));
            ligne.add(emprunt.getLivre().getTitre());
            ligne.add(String.valueOf(emprunt.getJourRetour()));
            ligne.add(emprunt.getStatut().toString());
            termines.add(ligne);
        }
        grilleEmpruntsTermines.mettreAJour(termines);

        Vector<Vector<String>> reservations = new Vector<>();
        for (Reservation reservation : utilisateur.getReservations()) {
            Vector<String> ligne = new Vector<>();
            ligne.add(String.valueOf(reservation.getId()));
            ligne.add(reservation.getLivre().getTitre());
            ligne.add(reservation.getStatut().toString());
            reservations.add(ligne);
        }
        grilleReservations.mettreAJour(reservations);
    }

    @Override
    public void seMettreAJour(Observable observable) {
        mettreAJourInformations();
    }


    @Override
    public void dispose() {
        gestionnaireBibliotheque.retirerObservateur(this);
        super.dispose();
    }
}