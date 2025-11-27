package controleurs;

import modeles.MaisonResidentielle;
import modeles.Etudiant;
import vues.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Contrôleur de la vue de mise en page des étudiants.
 * <p>
 * Ce contrôleur gère les actions sur la vue du layout étudiant
 * telles que l'ajout d'un étudiant, l'affichage du menu de tri,
 * et le tri des étudiants étrangers.
 * </p>
 * 
 * @author LE NHAT MINH
 */
public class ControleurVueLayoutEtudiant implements ActionListener {

    // ------------------------------------
    // CONSTANTES ACTION
    // ------------------------------------
    /** Action pour ajouter un étudiant. */
    public static final String ACTION_AJOUTE_ETUDIANT = "AJOUTE";
    /** Action pour afficher le menu de tri des étudiants. */
    public static final String ACTION_MENU_TRIE_ETUDIANT = "MENU";
    /** Action pour trier et afficher seulement les étudiants étrangers. */
    public static final String ACTION_TRIE_ETUDIANT_ETRANGE = "ETRANGE";

    // ------------------------------------
    // ATTRIBUTS
    // ------------------------------------
    private MaisonResidentielle _maison;
    private VueLayoutEtudiant _vue;

    // ------------------------------------
    // CONSTRUCTEUR
    // ------------------------------------
    /**
     * Construit le contrôleur pour la vue de mise en page des étudiants.
     *
     * @param maison l'instance de MaisonResidentielle contenant la liste des étudiants
     * @param vue    la vue de mise en page des étudiants
     */
    public ControleurVueLayoutEtudiant(MaisonResidentielle maison, VueLayoutEtudiant vue) {
        _maison = maison;
        _vue = vue;

        _vue.getbtnAjouteEtudiant().addActionListener(this);
        _vue.getbtnMenuEtudiant().addActionListener(this);

        Component source = _vue.getPopup().getComponent(0);
        if (source instanceof JCheckBoxMenuItem trieEtranger)
            trieEtranger.addActionListener(this);
    }

    // ------------------------------------
    // METHODES
    // ------------------------------------
    /**
     * Traite les actions de l'utilisateur.
     * <p>
     * Selon la commande de l'action ou le composant source, cette méthode :
     * <ul>
     *   <li>Ouvre la fenêtre d'ajout d'un étudiant.</li>
     *   <li>Affiche le menu de tri.</li>
     *   <li>Trie la liste des étudiants étrangers en fonction de l'état d'une case à cocher.</li>
     * </ul>
     * </p>
     *
     * @param e l'événement déclenché par l'action de l'utilisateur
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        String action = e.getActionCommand();

        if (action.equals(ACTION_AJOUTE_ETUDIANT)) {
            gererAjoutEtudiant();
        } else if (action.equals(ACTION_MENU_TRIE_ETUDIANT)) {
            gererAffichageMenu();
        } else if (e.getSource() instanceof JCheckBoxMenuItem && action.equals(ACTION_TRIE_ETUDIANT_ETRANGE)) {
            gererTriEtranger((JCheckBoxMenuItem) e.getSource());
        }
    }

    /**
     * Ouvre la fenêtre d'ajout d'un étudiant.
     */
    private void gererAjoutEtudiant() {
        new FenetreAjouteEtudiant(_maison, _vue);
    }

    /**
     * Affiche le menu de tri des étudiants.
     */
    private void gererAffichageMenu() {
        _vue.getPopup().show(_vue.getbtnMenuEtudiant(), 0, _vue.getbtnMenuEtudiant().getHeight());
    }

    /**
     * Trie les étudiants étrangers en fonction de l'état d'une case à cocher.
     *
     * @param source La case à cocher indiquant le tri des étudiants étrangers
     */
    private void gererTriEtranger(JCheckBoxMenuItem source) {
        if (source.isSelected()) {
            _vue.getListEtudiants().clear();
            _vue.getCenterPanel().removeAll();

            for (int i = 0; i < _maison.getSize(); i++) {
                if (!_maison.getEtudiant(i).getNationalite().equalsIgnoreCase("Francais")) {
                    VueEtudiantPanel tmp = new VueEtudiantPanel(_maison.getEtudiant(i));
                    new ControleurVueEtudiantPanel(_maison.getEtudiant(i), tmp, _vue);
                    _vue.getListEtudiants().add(tmp);
                    _vue.getCenterPanel().add(tmp);
                }
            }
        } else {
            _vue.getListEtudiants().clear();
            _vue.getCenterPanel().removeAll();
            _vue.fillList();
        }

        _vue.getCenterPanel().revalidate();
        _vue.getCenterPanel().repaint();
    }
}
