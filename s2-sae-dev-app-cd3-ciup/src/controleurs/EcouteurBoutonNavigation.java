package controleurs;

import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import ciup.ApplicationCIUP;
import vues.*;
import modeles.*;

/**
 * Écouteur personnalisé pour les boutons de navigation latérale.
 * <p>
 * Ce contrôleur gère le changement de contenu affiché dans la fenêtre principale
 * en fonction du bouton cliqué (liste d'attente, étudiant, événement ou maison).
 * </p>
 * 
 * @author LI SONG
 */
public class EcouteurBoutonNavigation implements ActionListener {

    // ------------------------------------
    // ATTRIBUTS
    // ------------------------------------
    private Component composantAAfficher;
    private ApplicationCIUP fenetrePrincipale;
    private boolean estBoutonParametres;
    private boolean pourListeAttente;
    private boolean pourEvenement;
    private boolean pourEtudiant;
    private boolean pourMaison;

    // ------------------------------------
    // CONSTRUCTEUR
    // ------------------------------------
    /**
     * Constructeur pour les boutons standards.
     * 
     * @param s Le type d'action sous forme de chaîne ("liste", "evenement", "etudiant", "maison", "parametre")
     */
    public EcouteurBoutonNavigation(String s) {
        if (s.equals("liste")) {
            pourListeAttente = true;
        } else if (s.equals("evenement")) {
            pourEvenement = true;
        } else if (s.equals("etudiant")) {
            pourEtudiant = true;
        } else if (s.equals("maison")) {
            pourMaison = true;
        } else if (s.equals("parametre")) {
            estBoutonParametres = true;
        }
    }

    /**
     * Constructeur pour le bouton paramètres.
     */
    public EcouteurBoutonNavigation() {
        this.estBoutonParametres = true;
    }

    // ------------------------------------
    // METHODES
    // ------------------------------------
    /**
     * Gère l'événement déclenché par un clic sur l'un des boutons de navigation.
     * <p>
     * En fonction du bouton cliqué, le contenu affiché dans la fenêtre principale est modifié.
     * </p>
     *
     * @param evenement L'événement généré par l'interaction utilisateur.
     */
    @Override
    public void actionPerformed(ActionEvent evenement) {
        fenetrePrincipale = ApplicationCIUP.getInstance();

        if (pourListeAttente) {
            gererNavigation(new ListeAttente());
        } else if (pourEtudiant) {
            gererNavigation(new VueLayoutEtudiant((MaisonResidentielle) fenetrePrincipale.getMaison()));
        } else if (pourEvenement) {
            gererNavigation(new VueEvenement());
        } else if (pourMaison) {
            gererNavigation(new VueAccueil(fenetrePrincipale.getCIUP()));
        }
    }

    /**
     * Change le contenu affiché dans la fenêtre principale.
     * 
     * @param nouvelleVue La vue à afficher
     */
    private void gererNavigation(Component nouvelleVue) {
        System.out.println("Changement de page déclenché");
        fenetrePrincipale.setContenu(nouvelleVue);
    }
}
