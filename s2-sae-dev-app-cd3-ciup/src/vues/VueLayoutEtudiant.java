package vues;

import modeles.MaisonResidentielle;
import modeles.Etudiant;
import controleurs.*;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.ArrayList;

/**
 * Vue affichant la liste des étudiants d'une maison résidentielle.
 * <p>
 * Cette classe permet d'afficher les étudiants sous forme de panneaux,
 * avec des options pour ajouter, trier et modifier les étudiants.
 * </p>
 *
 * @author LE NHAT MINH
 */
public class VueLayoutEtudiant extends JPanel {

    // ------------------------------------
    // CONSTANTES D'ACTION
    // ------------------------------------
    /** Action pour ajouter un étudiant */
    public static final String ACTION_AJOUTE_ETUDIANT = "AJOUTE";
    /** Action pour afficher le menu de tri des étudiants */
    public static final String ACTION_MENU_TRIE_ETUDIANT = "MENU";
    /** Action pour trier les étudiants étrangers */
    public static final String ACTION_TRIE_ETUDIANT_ETRANGE = "ETRANGE";

    // ------------------------------------
    // ATTRIBUTS
    // ------------------------------------
    /** Référence à la maison résidentielle associée */
    private MaisonResidentielle _maison;

    /** Panneau supérieur contenant le titre et les boutons */
    private JPanel topPanel;
    /** Panneau central affichant les panneaux d'étudiant */
    private JPanel centerPanel;
    /** Liste des panneaux représentant chaque étudiant */
    private ArrayList<VueEtudiantPanel> listEtudiants;

    private JButton btnAjouteEtudiant;
    private JButton btnMenuEtudiant;

    private JPopupMenu popup;
    private JCheckBoxMenuItem trieEtranger;

    // ------------------------------------
    // CONSTRUCTEUR
    // ------------------------------------
    /**
     * Constructeur de la vue affichant la liste des étudiants.
     *
     * @param maison La maison résidentielle associée
     */
    public VueLayoutEtudiant(MaisonResidentielle maison) {
        listEtudiants = new ArrayList<>();
        _maison = maison;

        setLayout(new BorderLayout());
        setBackground(Color.LIGHT_GRAY);

        initialiserPanneaux();
        initialiserBoutons();

        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(centerPanel), BorderLayout.CENTER);

        // Création du contrôleur principal
        new ControleurVueLayoutEtudiant(_maison, this);

        fillList();
    }

    // ------------------------------------
    // MÉTHODES D'INITIALISATION
    // ------------------------------------
    /**
     * Initialise les panneaux principaux.
     */
    private void initialiserPanneaux() {
        topPanel = new JPanel(new BorderLayout());
        topPanel.setBorder(new EmptyBorder(10, 20, 10, 20));

        centerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT)) {
            @Override
            public Dimension getPreferredSize() {
                int hgap = ((FlowLayout) getLayout()).getHgap();
                int vgap = ((FlowLayout) getLayout()).getVgap();

                int width = getParent() != null ? getParent().getWidth() : 600;
                Insets insets = getInsets();

                int availableWidth = width - insets.left - insets.right;
                int x = 0, y = 0, rowHeight = 0;

                for (Component comp : getComponents()) {
                    Dimension d = comp.getPreferredSize();
                    if (x == 0 || x + d.width <= availableWidth) {
                        if (x > 0) x += hgap;
                        x += d.width;
                        rowHeight = Math.max(rowHeight, d.height);
                    } else {
                        y += rowHeight + vgap;
                        x = d.width;
                        rowHeight = d.height;
                    }
                }

                y += rowHeight;
                return new Dimension(width, y + insets.top + insets.bottom + 20);
            }
        };
        centerPanel.setBackground(Color.RED);

        JLabel lbletudiant = new JLabel("Étudiants");
        lbletudiant.setFont(new Font("Arial", Font.PLAIN, 26));

        topPanel.add(lbletudiant, BorderLayout.WEST);
    }

    /**
     * Initialise les boutons et leur menu de tri.
     */
    private void initialiserBoutons() {
        JPanel buttonPanel = new JPanel(new GridLayout(1, 2));
        btnAjouteEtudiant = new JButton("Ajouter Étudiant");
        btnMenuEtudiant = new JButton("Menu Étudiant");

        popup = new JPopupMenu();
        trieEtranger = new JCheckBoxMenuItem("Étranger");
        popup.add(trieEtranger);

        btnAjouteEtudiant.setActionCommand(ACTION_AJOUTE_ETUDIANT);
        btnMenuEtudiant.setActionCommand(ACTION_MENU_TRIE_ETUDIANT);
        trieEtranger.setActionCommand(ACTION_TRIE_ETUDIANT_ETRANGE);

        buttonPanel.setBackground(Color.YELLOW);
        buttonPanel.add(btnMenuEtudiant);
        buttonPanel.add(btnAjouteEtudiant);

        topPanel.add(buttonPanel, BorderLayout.EAST);
    }

    // ------------------------------------
    // MÉTHODES DE MISE À JOUR
    // ------------------------------------
    /**
     * Remplit la liste des étudiants à partir de la maison résidentielle.
     */
    public void fillList() {
        for (int i = 0; i < _maison.getSize(); i++) {
            VueEtudiantPanel tmp = new VueEtudiantPanel(_maison.getEtudiant(i));
            new ControleurVueEtudiantPanel(_maison.getEtudiant(i), tmp, this);
            listEtudiants.add(tmp);
            centerPanel.add(tmp);
        }
    }

    /**
     * Met à jour l'affichage des étudiants.
     */
    public void redraw() {
        centerPanel.removeAll();
        listEtudiants.clear();
        fillList();
        centerPanel.revalidate();
        centerPanel.repaint();
    }

    // ------------------------------------
    // GETTERS
    // ------------------------------------
    /**
     * Retourne le bouton permettant d'ajouter un étudiant.
     *
     * @return le bouton Ajouter Étudiant
     */
    public JButton getbtnAjouteEtudiant() {
        return btnAjouteEtudiant;
    }

    /**
     * Retourne le bouton permettant d'afficher le menu des étudiants.
     *
     * @return le bouton Menu Étudiant
     */
    public JButton getbtnMenuEtudiant() {
        return btnMenuEtudiant;
    }

    /**
     * Retourne le menu contextuel de tri des étudiants.
     *
     * @return le menu contextuel
     */
    public JPopupMenu getPopup() {
        return popup;
    }

    /**
     * Retourne le panneau central contenant les étudiants.
     *
     * @return le panneau central
     */
    public JPanel getCenterPanel() {
        return centerPanel;
    }

    /**
     * Retourne la liste des panneaux représentant les étudiants.
     *
     * @return la liste des étudiants
     */
    public ArrayList<VueEtudiantPanel> getListEtudiants() {
        return listEtudiants;
    }
}
