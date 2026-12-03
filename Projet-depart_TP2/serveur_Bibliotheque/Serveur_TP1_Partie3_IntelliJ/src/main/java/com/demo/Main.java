/*
 * ================================================================
 * CODE FOURNI - INF111
 * Noyau client-serveur
 *
 * Auteur original : Professeur Abdelmoumene  Toudeft
 *
 * Ce fichier fait partie du noyau client-serveur fourni aux etudiants.
 * Le code de communication est deja fonctionnel et ne doit pas etre
 * modifie, sauf indication contraire dans l'enonce du travail pratique.
 * ================================================================
 */

package com.demo;

import com.atoudeft.serveur.Config;
import com.atoudeft.serveur.Serveur;
import gestionnaireBibliotheque.GestionnaireBibliotheque;
import observer.Observable;
import observer.Observateur;

import java.util.Scanner;

/**
 * Programme simple de demonstration d'un serveur. Le programme demarre un serveur qui se met a ecouter
 * l'arrivee de connexions.
 *
 * @author Abdelmoumene Toudeft (Abdelmoumene.Toudeft@etsmtl.ca)
 * @version 1.0
 * @since 2023-09-01
 */
public class Main {
    /**
     * Methode principale du programme.
     *
     * @param args Arguments du programme
     */
    public static void main(String[] args) {

        Scanner clavier = new Scanner(System.in);
        String saisie;

        GestionnaireBibliotheque gb = new GestionnaireBibliotheque();

        // Observateur temporaire pour valider le patron Observer avant l'arrivee de la vue
        Observateur observateurTest = new Observateur() {
            @Override
            public void seMettreAJour(Observable observable) {
                if (observable instanceof GestionnaireBibliotheque) {
                    GestionnaireBibliotheque g = (GestionnaireBibliotheque) observable;
                    System.out.println("[OBSERVER] Activite : " + g.getDernierMessageActivite());
                    System.out.println("[OBSERVER] Stats -> Livres disp: " + g.compterLivresDisponibles()
                            + " | Empruntes: " + g.compterLivresEmpruntes()
                            + " | Reserves: " + g.compterLivresReserves()
                            + " | Auth: " + g.getUtilisateursAuthentifies().size()
                            + " | Emprunts en cours: " + g.compterEmpruntsEnCours()
                            + " | Termines: " + g.compterEmpruntsTermines()
                            + " | Res. attente: " + g.compterReservationsEnAttente());
                }
            }
        };

        gb.ajouterObservateur(observateurTest);

        Serveur serveur = new Serveur(Config.PORT_SERVEUR, gb);
        if (serveur.demarrer()) {
            System.out.println("Serveur demarre et a l'ecoute.");
            System.out.println("Saisissez EXIT pour arreter le serveur.");
            saisie = clavier.nextLine();
            while (!"EXIT".equals(saisie)) {
                System.out.println("??? Saisissez EXIT pour arreter le serveur.");
                saisie = clavier.nextLine();
            }
        }

        serveur.arreter();
    }
}
