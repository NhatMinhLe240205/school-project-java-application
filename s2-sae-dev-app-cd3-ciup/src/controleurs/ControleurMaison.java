package controleurs;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

import ciup.ApplicationCIUP;
import java.util.ArrayList;
import modeles.*;
import vues.*;

/**
 * Contrôleur pour gérer les actions liées aux maisons dans l'application.
 * <p>
 * Ce contrôleur gère tout ce qui concerne les maisons, que ce soit pour afficher
 * les détails d'une maison résidentielle ou internationale, ou pour lancer le formulaire
 * d'ajout d'une maison. Il récupère le modèle CIUP et la vue d'accueil et se charge
 * d'enregistrer les écouteurs sur les boutons.
 * </p>
 * 
 * @author EL MOKHTARI BILAL
 */
public class ControleurMaison implements ActionListener {

    // ------------------------------------
    // CONSTANTES ACTION
    // ------------------------------------
    public static final String ACTION_MAISON_INTERNATIONALE = "MAISON_INTER";
    public static final String ACTION_MAISON_RESIDENTIELLE = "MAISON_RES";
    public static final String ACTION_AJOUTER_MAISON = "AJOUTER_MAISON";

    // ------------------------------------
    // ATTRIBUTS
    // ------------------------------------
    private CIUP _modele;
    private VueAccueil _vue;
    private ArrayList<MaisonResidentielle> _maisonsResidentielles;

    // ------------------------------------
    // CONSTRUCTEUR
    // ------------------------------------
    /**
     * Crée un nouveau contrôleur pour la gestion des maisons.
     * <p>
     * Il récupère le modèle CIUP et la vue d'accueil, enregistre l'écouteur sur le bouton
     * d'ajout ainsi que sur les boutons existants des maisons résidentielles.
     * </p>
     *
     * @param modele Le modèle de l'application
     * @param vue    La vue d'accueil affichant les maisons
     */
    public ControleurMaison(CIUP modele, VueAccueil vue) {
        _modele = modele;
        _vue = vue;
        _maisonsResidentielles = _modele.getListeMaison();

        // Si aucune maison internationale n'est définie, on en crée une par défaut.
        if (_modele.getMaisonInternationale() == null) {
            _modele.setMaisonInternationale(new MaisonInternationale());
        }

        // Ajout des écouteurs aux boutons
        _vue.getBtnAjouter().addActionListener(this);
        for (JButton btnMaison : _vue.getBoutonsMaisons()) {
            btnMaison.addActionListener(this);
        }
    }

    // ------------------------------------
    // METHODES
    // ------------------------------------
    /**
     * Enregistre un nouvel écouteur sur un bouton de maison.
     *
     * @param nouveauBouton Le bouton sur lequel ajouter l'écouteur
     */
    public void enregistrerNouveauBouton(JButton nouveauBouton) {
        nouveauBouton.addActionListener(this);
    }

    /**
     * Gère les actions en fonction du bouton cliqué.
     * <p>
     * Lorsqu'une action est déclenchée, on récupère la maison associée et,
     * selon l'action, on affiche les détails ou on lance le formulaire d'ajout.
     * </p>
     *
     * @param e L'événement déclenché par l'utilisateur
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        String action = e.getActionCommand();

        if (action.equals(ACTION_MAISON_INTERNATIONALE)) {
            gererClicMaisonInternationale();
        } else if (action.equals(ACTION_MAISON_RESIDENTIELLE)) {
            gererClicMaisonResidentielle(e.getSource());
        } else if (action.equals(ACTION_AJOUTER_MAISON)) {
            gererAjoutMaison();
        }

        _vue.redessiner();
    }

    /**
     * Gère le clic sur la maison internationale.
     */
    private void gererClicMaisonInternationale() {
        MaisonInternationale maison = _modele.getMaisonInternationale();
        System.out.println("Clic sur la maison internationale: " + maison.getNom());
    }

    /**
     * Gère le clic sur une maison résidentielle.
     *
     * @param source Le bouton qui a déclenché l'action
     */
    private void gererClicMaisonResidentielle(Object source) {
        for (int i = 0; i < _vue.getBoutonsMaisons().size(); i++) {
            if (_vue.getBoutonsMaisons().get(i) == source) {
                MaisonResidentielle maison = _maisonsResidentielles.get(i);
                System.out.println("Ouverture des détails pour la maison: " + maison.getNom());

                Frame parentFrame = (Frame) SwingUtilities.getWindowAncestor(_vue);
                VueDetailsMaison details = new VueDetailsMaison(parentFrame, maison, _modele, _vue);
                details.setVisible(true);
                return;
            }
        }
        System.out.println("Maison non trouvée pour le bouton cliqué");
    }

    /**
     * Gère le clic sur le bouton "Ajouter une maison".
     */
    private void gererAjoutMaison() {
        System.out.println("Ouverture du formulaire de création de maison");
        Frame parentFrame = (Frame) SwingUtilities.getWindowAncestor(_vue);
        VueCreationMaison creationDialog = new VueCreationMaison(parentFrame, _modele);
        creationDialog.setVisible(true);

        if (creationDialog.isValidated()) {
            int nouvelId = _maisonsResidentielles.size() + 1;
            MaisonResidentielle nouvelleMaison = new MaisonResidentielle(
                    nouvelId,
                    creationDialog.getNom(),
                    new Directeur(1, creationDialog.getDirecteurNom(), creationDialog.getDirecteurPrenom(), 1, 1, 1, null),
                    creationDialog.getGpsX(),
                    creationDialog.getGpsY(),
                    creationDialog.getNbChambres(),
                    creationDialog.getNationalite()
            );

            _modele.ajouterMaison(nouvelleMaison);
            VueMaison nouvelleVueMaison = new VueMaison(nouvelleMaison, "./images/maison-allemagne.jpg",
                    "Description de la maison " + nouvelleMaison.getNationalite());

            _vue.ajouterMaisonResidentielle(nouvelleVueMaison);
            int index = _vue.getBoutonsMaisons().size() - 1;
            JButton dernierBouton = _vue.getBoutonsMaisons().get(index);
            enregistrerNouveauBouton(dernierBouton);

            System.out.println("Nouvelle maison créée: " + nouvelleMaison.getNom());
        } else {
            System.out.println("Création de maison annulée");
        }
    }
}
