package controleur;

import gestionnaireBibliotheque.GestionnaireBibliotheque;
import vue.MiniServeurBibliothequeUI;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class EcouteurMenuApplication implements ActionListener {
    public static final String ACTION_AJOUTER_LIVRE = "AJOUTER_LIVRE";
    public static final String ACTION_STATISTIQUES = "STATISTIQUES";

    private final MiniServeurBibliothequeUI fenetrePrincipale;
    private final GestionnaireBibliotheque gestionnaireBibliotheque;

    public EcouteurMenuApplication(MiniServeurBibliothequeUI fenetrePrincipale, GestionnaireBibliotheque gestionnaireBibliotheque) {
        this.fenetrePrincipale = fenetrePrincipale;
        this.gestionnaireBibliotheque = gestionnaireBibliotheque;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String commande = e.getActionCommand();

        if(ACTION_AJOUTER_LIVRE.equals(commande)){
            AjoutLivreDialogque dialogue = new AjoutLivreDialogue(fenetrePrincipale, gestionnaireBibliotheque);
            dialogue.setVisible(true);
        } else if (ACTION_STATISTIQUES.equals(commande)) {
            StatistiquesBibliothequeDialogue dialogue = new StatistiqueBibliothequeDialogue(fenetrePrincipale,gestionnaireBibliotheque);
            dialogue.setVisible(true);
        }
    }
}
