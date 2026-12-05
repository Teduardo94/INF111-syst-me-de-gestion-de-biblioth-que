package controleur;

import gestionnaireBibliotheque.GestionnaireBibliotheque;
import gestionnaireBibliotheque.Utilisateur;
import vue.InfosUtilisateurDialogue;
import vue.PanneauUtilisateurs;
import vue.MiniServeurBibliothequeUI;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class EcouteurListeUtilisateurs extends MouseAdapter {
    private final MiniServeurBibliothequeUI fenetrePrincipale;
    private final PanneauUtilisateurs panneauUtilisateurs;
    private final GestionnaireBibliotheque gestionnaireBibliotheque;

    public EcouteurListeUtilisateurs(MiniServeurBibliothequeUI fenetrePrincipale,
                                     PanneauUtilisateurs panneauUtilisateurs,
                                     GestionnaireBibliotheque gestionnaireBibliotheque) {
        this.fenetrePrincipale = fenetrePrincipale;
        this.panneauUtilisateurs = panneauUtilisateurs;
        this.gestionnaireBibliotheque = gestionnaireBibliotheque;
    }

    @Override
    public void mouseClicked(MouseEvent e){
        if(e.getClickCount() == 2){
            int ligne = panneauUtilisateurs.getLigneSelectionnee();
            Utilisateur utilisateur = panneauUtilisateurs.getUtilisateurA(ligne);

            if(utilisateur != null){
                InfosUtilisateurDialogue dialogue = new InfosUtilisateurDialogue(
                        fenetrePrincipale,gestionnaireBibliotheque,utilisateur.getId()
                );
                dialogue.setVisible(true);
            }
        }
    }
}
