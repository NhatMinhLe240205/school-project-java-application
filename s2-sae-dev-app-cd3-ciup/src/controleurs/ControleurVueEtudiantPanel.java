package controleurs;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import modeles.MaisonResidentielle;
import modeles.Etudiant;
import vues.*;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

/**
 * Contrôleur pour le panneau étudiant.
 * <p>
 * Cette classe gère les actions sur le panneau d'un étudiant dans la vue.
 * Elle permet de supprimer ou modifier un étudiant.
 * Lorsqu'on clique sur le bouton de suppression, l'utilisateur reçoit une confirmation
 * avant que l'étudiant ne soit retiré de la liste de sa maison.
 * Pour la modification, une nouvelle fenêtre de modification s'ouvre.
 * </p>
 *
 * @author LE NHAT MINH
 */
public class ControleurVueEtudiantPanel implements ActionListener {

    // ------------------------------------
    // CONSTANTES ACTION
    // ------------------------------------
    public static final String ACTION_SUPPRIME_ETUDIANT = "SUPPRIME";
    public static final String ACTION_MODIFIE_ETUDIANT = "MODIFIE";

    // ------------------------------------
    // ATTRIBUTS
    // ------------------------------------
    private Etudiant _etudiant;
    private VueEtudiantPanel _vue;
    private VueLayoutEtudiant _grandvue;

    // ------------------------------------
    // CONSTRUCTEUR
    // ------------------------------------
    /**
     * Construit le contrôleur avec l'étudiant concerné, la vue du panneau étudiant
     * et la grande vue globale.
     *
     * @param etudiant l'étudiant affiché dans ce panneau
     * @param vue      le panneau étudiant
     * @param grandvue la vue principale qui regroupe l'ensemble des panneaux étudiants
     */
    public ControleurVueEtudiantPanel(Etudiant etudiant, VueEtudiantPanel vue, VueLayoutEtudiant grandvue) {
        _etudiant = etudiant;
        _vue = vue;
        _grandvue = grandvue;

        _vue.getBtnSuprime().addActionListener(this);
        _vue.getBtnModifie().addActionListener(this);
    }

    // ------------------------------------
    // METHODES
    // ------------------------------------
    /**
     * En fonction du bouton cliqué, supprime ou modifie l'étudiant.
     *
     * @param e l'événement déclenché par le clic sur un bouton
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        // Suppression de l'étudiant
        if (ACTION_SUPPRIME_ETUDIANT.equals(e.getActionCommand())) {
            gererSuppressionEtudiant();
        }
        // Modification de l'étudiant
        else if (ACTION_MODIFIE_ETUDIANT.equals(e.getActionCommand())) {
            gererModificationEtudiant();
        }
    }

    /**
     * Gère la suppression d'un étudiant après confirmation de l'utilisateur.
     */
    private void gererSuppressionEtudiant() {
        int result = JOptionPane.showConfirmDialog(null, "Êtes-vous sûr de vouloir supprimer cet étudiant ?", 
                "Confirmer la suppression", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

        if (result == JOptionPane.YES_OPTION) {
            for (int i = 0; i < _etudiant.getMaison().getSize(); i++) {
                if (_etudiant.getMaison().getEtudiant(i).getId() == _etudiant.getId()) {
                    _etudiant.getMaison().supprimeEtudiant(i);
                }
            }
            _grandvue.redraw();
            System.out.println("Étudiant supprimé. Nombre d'étudiants restants dans la maison : " + _etudiant.getMaison().getSize());
        } else {
            System.out.println("Suppression annulée.");
        }
    }

    /**
     * Ouvre une fenêtre de modification des informations de l'étudiant.
     */
    private void gererModificationEtudiant() {
        new FenetreModifeEtudiant(_etudiant, _vue);
    }
}
