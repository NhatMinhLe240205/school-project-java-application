package vues;

import modeles.*;
import modeles.Menu;
import controleurs.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Vue permettant de gérer un restaurant universitaire (RestoU).
 * <p>
 * Cette classe affiche les informations du restaurant universitaire,
 * ses menus et leurs plats. Elle permet d'ajouter ou supprimer des plats
 * ainsi que de passer une commande.
 * </p>
 * 
 * @author DIALLO OUMAR
 */
public class VueRestoU extends JPanel {

    // ------------------------------------
    // CONSTANTES D'ACTION
    // ------------------------------------
    /** Action pour ajouter un plat */
    public static final String ACTION_AJOUT_PLAT = "AJOUT_PLAT";
    /** Action pour supprimer un plat */
    public static final String ACTION_SUPPR_PLAT = "SUPPR_PLAT";

    // ------------------------------------
    // ATTRIBUTS
    // ------------------------------------
    private RestosU _modele;
    private JLabel labelInfos;
    private JButton _ajoutPlatButton;
    private JButton _supprPlatButton;
    private JButton _commanderMenuButton;
    private JButton _ajoutMenuButton;
    private JButton _supprMenuButton;
    private JTable menuTable;
    private DefaultTableModel tableModel;
    private JList<String> platsList;
    private DefaultListModel<String> platsModel;

    // ------------------------------------
    // CONSTRUCTEUR
    // ------------------------------------
    /**
     * Constructeur de la vue pour un restaurant universitaire.
     *
     * @param modele Le restaurant universitaire à afficher
     */
    public VueRestoU(RestosU modele) {
        this._modele = modele;
        setBackground(new Color(240, 248, 255)); // AliceBlue
        setLayout(new BorderLayout());

        initialiserInterface();
        configurerTable();
        redessiner();
    }

    // ------------------------------------
    // MÉTHODES D'INITIALISATION
    // ------------------------------------
    /**
     * Initialise l'interface graphique.
     */
    private void initialiserInterface() {
        labelInfos = new JLabel(_modele.toString());
        labelInfos.setFont(new Font("Arial", Font.BOLD, 14));
        labelInfos.setForeground(new Color(30, 60, 90));
        labelInfos.setHorizontalAlignment(SwingConstants.CENTER);

        JPanel haut = new JPanel(new BorderLayout());
        haut.setBackground(new Color(240, 248, 255));
        haut.add(labelInfos, BorderLayout.NORTH);

        creerBoutons(haut);
        add(haut, BorderLayout.NORTH);
    }

    /**
     * Configure la table des menus et la liste des plats.
     */
    private void configurerTable() {
        String[] colonnes = { "Jour", "Mois", "Année", "Type", "Nombre de plats" };
        tableModel = new DefaultTableModel(colonnes, 0);
        menuTable = new JTable(tableModel);
        menuTable.setRowHeight(25);
        menuTable.setFont(new Font("SansSerif", Font.PLAIN, 12));
        menuTable.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
        menuTable.setGridColor(Color.GRAY);
        menuTable.setSelectionBackground(new Color(173, 216, 230));

        platsModel = new DefaultListModel<>();
        platsList = new JList<>(platsModel);

        JPanel centre = new JPanel(new GridLayout(1, 2));
        centre.setBackground(Color.WHITE);
        centre.add(new JScrollPane(menuTable));
        centre.add(new JScrollPane(platsList));

        add(centre, BorderLayout.CENTER);
    }

    /**
     * Crée et ajoute les boutons à l'interface.
     *
     * @param panneau Le panneau contenant les boutons
     */
    private void creerBoutons(JPanel panneau) {
        JPanel boutonPanel = new JPanel();
        boutonPanel.setBackground(new Color(240, 248, 255));

        _ajoutPlatButton = new JButton("Ajouter Plat");
        _supprPlatButton = new JButton("Supprimer Plat");
        _commanderMenuButton = new JButton("Commander ce menu");
        _ajoutMenuButton = new JButton("Ajouter Menu");
        _supprMenuButton = new JButton("Supprimer Menu");

        // Configuration des couleurs des boutons
        JButton[] buttons = { _ajoutPlatButton, _supprPlatButton, _commanderMenuButton, _ajoutMenuButton, _supprMenuButton };
        Color[] colors = { new Color(173, 216, 230), new Color(250, 128, 114), new Color(144, 238, 144),
                new Color(221, 160, 221), new Color(255, 182, 193) };

        for (int i = 0; i < buttons.length; i++) {
            buttons[i].setBackground(colors[i]);
            buttons[i].setFont(new Font("Tahoma", Font.BOLD, 12));
            buttons[i].setFocusPainted(false);
            boutonPanel.add(buttons[i]);
        }

        panneau.add(boutonPanel, BorderLayout.SOUTH);
    }

    // ------------------------------------
    // MÉTHODES DE MISE À JOUR
    // ------------------------------------
    /**
     * Met à jour l'affichage des menus.
     */
    public void redessiner() {
        labelInfos.setText(_modele.toString());
        tableModel.setRowCount(0);
        List<Menu> menus = _modele.getMenus();

        for (Menu m : menus) {
            Object[] row = { m.getJour(), m.getMois(), m.getAnnee(), m.getType(), m.getPlats().size() };
            tableModel.addRow(row);
        }
    }

    /**
     * Met à jour la liste des plats affichés pour un menu sélectionné.
     *
     * @param indexMenu L'index du menu sélectionné
     */
    public void mettreAJourListePlatsPourMenu(int indexMenu) {
        platsModel.clear();
        if (indexMenu >= 0 && indexMenu < _modele.getMenus().size()) {
            Menu menu = _modele.getMenus().get(indexMenu);
            for (Plat p : menu.getPlats()) {
                platsModel.addElement(p.getNom() + " - " + p.getPrix() + "€");
            }
        }
    }

    // ------------------------------------
    // GETTERS
    // ------------------------------------
    public JTable getMenuTable() {
        return menuTable;
    }

    public JButton getAjoutPlatButton() {
        return _ajoutPlatButton;
    }

    public JButton getSupprPlatButton() {
        return _supprPlatButton;
    }

    public JButton getCommanderMenuButton() {
        return _commanderMenuButton;
    }

    public JList<String> getPlatsList() {
        return platsList;
    }

    public JButton getAjoutMenuButton() {
        return _ajoutMenuButton;
    }

    public JButton getSupprMenuButton() {
        return _supprMenuButton;
    }
}
