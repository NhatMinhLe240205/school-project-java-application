package vues;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import javax.swing.*;
import ciup.ApplicationCIUP;

/**
 * Panel affichant les informations de l'administrateur et de la maison.
 * <p>
 * Ce panneau est conçu pour afficher le nom de l'administrateur et la maison sélectionnée.
 * </p>
 * 
 * @author LI SONG
 */
public class PanelBout extends JPanel {

    // ------------------------------------
    // ATTRIBUTS
    // ------------------------------------
    private static final String NOM_ADMINISTRATEUR = "Dubois Léa";
    private static PanelBout instance;

    private String nomMaison;
    private JLabel labelAdministrateur;
    private JPanel panelAdministrateur;
    private JLabel labelMaison;
    private JLabel labelWide;

    // ------------------------------------
    // CONSTRUCTEUR
    // ------------------------------------
    /**
     * Retourne l'instance unique de PanelBout (Singleton).
     *
     * @return l'instance de PanelBout
     */
    public static PanelBout getInstance() {
        if (instance == null) {
            instance = new PanelBout();
        }
        return instance;
    }

    /**
     * Constructeur privé initialisant le panneau.
     */
    private PanelBout() {
        super();
        nomMaison = "Maison Non choisi";
        initialiserPanel();
    }

    // ------------------------------------
    // METHODES
    // ------------------------------------
    /**
     * Initialise l'affichage du panneau.
     */
    private void initialiserPanel() {
        setLayout(new GridBagLayout());
        GridBagConstraints contraintes = new GridBagConstraints();

        labelMaison = new JLabel(nomMaison);
        contraintes.gridx = 0;
        contraintes.weightx = 2;
        add(labelMaison, contraintes);

        contraintes.gridx = 1;
        contraintes.weightx = 4;
        labelWide = new JLabel(" ");
        add(labelWide, contraintes);

        contraintes.gridx = 2;
        contraintes.weightx = 2;
        panelAdministrateur = new JPanel();
        labelAdministrateur = new JLabel(NOM_ADMINISTRATEUR);
        panelAdministrateur.add(labelAdministrateur);
        add(panelAdministrateur, contraintes);
    }

    /**
     * Met à jour l'affichage des informations.
     */
    public void update() {
        nomMaison = ApplicationCIUP.getInstance().getMaison().getNom();
        labelMaison.setText(nomMaison);
        labelAdministrateur.setText(NOM_ADMINISTRATEUR);
        revalidate();
        repaint();
    }
}
