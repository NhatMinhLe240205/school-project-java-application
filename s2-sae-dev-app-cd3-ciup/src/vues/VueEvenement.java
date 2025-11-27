package vues;

import modeles.Evenement;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * Panel permettant de gérer les événements d'une maison résidentielle.
 * <p>
 * Cette classe affiche une table contenant les événements associés à la maison,
 * ainsi qu'une zone de description détaillée. Elle inclut des fonctionnalités pour 
 * ajouter, supprimer, modifier et rechercher des événements.
 * </p>
 * 
 * @author DIALLO OUMAR
 */
public class VueEvenement extends JPanel {

    // ------------------------------------
    // ATTRIBUTS
    // ------------------------------------
    private JTable tableEvenements;
    private DefaultTableModel tableModel;
    private JTextArea descriptionArea;

    private JButton btnAjouter;
    private JButton btnSupprimer;
    private JButton btnModifier;
    private JButton btnVoirDescription;
    private JButton btnRechercher;
    private JButton btnReserver;
    private JButton btnParticiper;

    private JLabel labelInfos;

    // ------------------------------------
    // CONSTRUCTEUR
    // ------------------------------------
    /**
     * Constructeur de la vue des événements.
     * <p>
     * Initialise les composants graphiques et les boutons d'interaction.
     * </p>
     */
    public VueEvenement() {
        initialiserInterface();
        configurerTable();
    }

    // ------------------------------------
    // MÉTHODES D'INITIALISATION
    // ------------------------------------
    /**
     * Initialise l'interface graphique.
     */
    private void initialiserInterface() {
        setLayout(new BorderLayout());
        setBackground(new Color(240, 248, 255));

        labelInfos = new JLabel("Gestion des événements de la maison", SwingConstants.CENTER);
        labelInfos.setFont(new Font("SansSerif", Font.BOLD, 16));
        labelInfos.setForeground(Color.DARK_GRAY);

        JPanel haut = new JPanel(new BorderLayout());
        haut.setBackground(new Color(240, 248, 255));
        haut.add(labelInfos, BorderLayout.NORTH);

        JPanel panelBoutons = new JPanel();
        panelBoutons.setBackground(new Color(240, 248, 255));

        creerBoutons(panelBoutons);

        haut.add(panelBoutons, BorderLayout.SOUTH);
        add(haut, BorderLayout.NORTH);
    }

    /**
     * Configure la table des événements et la zone de description.
     */
    private void configurerTable() {
        String[] colonnes = { "Nom", "Jour", "Mois", "Année", "Maison" };
        tableModel = new DefaultTableModel(colonnes, 0);
        tableEvenements = new JTable(tableModel);
        tableEvenements.setBackground(Color.WHITE);
        tableEvenements.setGridColor(Color.GRAY);
        tableEvenements.setSelectionBackground(new Color(200, 220, 255));

        descriptionArea = new JTextArea();
        descriptionArea.setEditable(false);
        descriptionArea.setBackground(Color.WHITE);
        descriptionArea.setForeground(Color.DARK_GRAY);
        descriptionArea.setFont(new Font("Monospaced", Font.PLAIN, 14));

        JPanel centre = new JPanel(new GridLayout(1, 2));
        centre.add(new JScrollPane(tableEvenements));
        centre.add(new JScrollPane(descriptionArea));

        add(centre, BorderLayout.CENTER);
    }

    /**
     * Crée les boutons et les ajoute au panneau.
     *
     * @param panelBoutons Le panneau contenant les boutons
     */
    private void creerBoutons(JPanel panelBoutons) {
        btnAjouter = new JButton("Ajouter");
        btnAjouter.setBackground(new Color(102, 204, 255));

        btnSupprimer = new JButton("Supprimer");
        btnSupprimer.setBackground(new Color(255, 153, 153));

        btnModifier = new JButton("Modifier");
        btnModifier.setBackground(new Color(255, 204, 102));

        btnVoirDescription = new JButton("Description");
        btnVoirDescription.setBackground(new Color(204, 204, 255));

        btnRechercher = new JButton("Rechercher");
        btnRechercher.setBackground(new Color(204, 255, 204));

        btnReserver = new JButton("Réserver");
        btnReserver.setBackground(new Color(255, 229, 204));

        btnParticiper = new JButton("Participer");
        btnParticiper.setBackground(new Color(204, 255, 229));

        for (JButton btn : new JButton[] { btnAjouter, btnSupprimer, btnModifier, btnVoirDescription, btnRechercher, btnReserver,
                btnParticiper }) {
            btn.setForeground(Color.BLACK);
            panelBoutons.add(btn);
        }
    }

    // ------------------------------------
    // GETTERS
    // ------------------------------------
    /**
     * Retourne la table contenant les événements.
     *
     * @return la table des événements
     */
    public JTable getTableEvenements() {
        return tableEvenements;
    }

    /**
     * Retourne le modèle de la table des événements.
     *
     * @return le modèle de la table
     */
    public DefaultTableModel getTableModel() {
        return tableModel;
    }

    /**
     * Retourne la zone de texte affichant la description des événements.
     *
     * @return la zone de description
     */
    public JTextArea getDescriptionArea() {
        return descriptionArea;
    }

    /**
     * Retourne le bouton permettant d'ajouter un événement.
     *
     * @return le bouton Ajouter
     */
    public JButton getBtnAjouter() {
        return btnAjouter;
    }

    /**
     * Retourne le bouton permettant de supprimer un événement.
     *
     * @return le bouton Supprimer
     */
    public JButton getBtnSupprimer() {
        return btnSupprimer;
    }

    /**
     * Retourne le bouton permettant de modifier un événement.
     *
     * @return le bouton Modifier
     */
    public JButton getBtnModifier() {
        return btnModifier;
    }

    /**
     * Retourne le bouton permettant de voir la description d'un événement.
     *
     * @return le bouton Voir Description
     */
    public JButton getBtnVoirDescription() {
        return btnVoirDescription;
    }

    /**
     * Retourne le bouton permettant de rechercher un événement.
     *
     * @return le bouton Rechercher
     */
    public JButton getBtnRechercher() {
        return btnRechercher;
    }

    /**
     * Retourne le bouton permettant de réserver un événement.
     *
     * @return le bouton Réserver
     */
    public JButton getBtnReserver() {
        return btnReserver;
    }

    /**
     * Retourne le bouton permettant de participer à un événement.
     *
     * @return le bouton Participer
     */
    public JButton getBtnParticiper() {
        return btnParticiper;
    }

    /**
     * Met à jour le texte de l'intitulé affiché en haut de l'interface.
     *
     * @param text Le texte à afficher
     */
    public void setLabelInfos(String text) {
        labelInfos.setText(text);
    }
}
