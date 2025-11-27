package vues;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.net.URL;
import javax.imageio.ImageIO;
import javax.swing.*;
import controleurs.EcouteurBoutonNavigation;

/**
 * Panel de navigation latérale gauche (pattern Singleton).
 * <p>
 * Contient les boutons de navigation principaux de l'application.
 * </p>
 * 
 * @author LI SONG
 */
public class PanelNavigationGauche extends JPanel {

    // ------------------------------------
    // ATTRIBUTS
    // ------------------------------------
    private static PanelNavigationGauche instance; // Instance unique du Singleton

    // Boutons de navigation
    private BoutonNavigation btnEtudiants;
    private BoutonNavigation btnListeAttente;
    private BoutonNavigation btnEvenements;
    private BoutonNavigation btnMaisons;
    private BoutonNavigation btnParametres;

    // ------------------------------------
    // CONSTRUCTEUR
    // ------------------------------------
    /**
     * Retourne l'instance unique du panel de navigation.
     *
     * @return l'instance unique de {@code PanelNavigationGauche}
     */
    public static PanelNavigationGauche getInstance() {
        if (instance == null) {
            instance = new PanelNavigationGauche();
        }
        return instance;
    }

    /**
     * Constructeur privé (pattern Singleton).
     */
    private PanelNavigationGauche() {
        super();
        initialiserPanel();
    }

    // ------------------------------------
    // METHODES
    // ------------------------------------
    /**
     * Initialise le panel et ses composants.
     */
    private void initialiserPanel() {
        // Configuration du layout
        setLayout(new GridBagLayout());
        GridBagConstraints contraintes = new GridBagConstraints();

        // Création des boutons de navigation
        creerBoutonsNavigation();

        // Ajout du logo CIUP
        ajouterLogoCIUP(contraintes);

        // Configuration et ajout des boutons
        configurerPositionBoutons(contraintes);

        // Style du panel
        setBorder(BorderFactory.createEmptyBorder(20, 50, 0, 50));
        setBackground(new Color(242, 242, 242));
    }

    /**
     * Crée les boutons de navigation avec leurs écouteurs.
     */
    private void creerBoutonsNavigation() {
        btnEtudiants = new BoutonNavigation("Étudiants", "etudiant.png");
        btnListeAttente = new BoutonNavigation("Liste d'attente", "list-attente.png");
        btnEvenements = new BoutonNavigation("Événements", "evenement.png");
        btnMaisons = new BoutonNavigation("Maisons", "maison.png");
        btnParametres = new BoutonNavigation("configuration.png");

        // Ajout des écouteurs
        btnEtudiants.addActionListener(new EcouteurBoutonNavigation("etudiant"));
        btnListeAttente.addActionListener(new EcouteurBoutonNavigation("liste"));
        btnEvenements.addActionListener(new EcouteurBoutonNavigation("evenement"));
        btnMaisons.addActionListener(new EcouteurBoutonNavigation("maison"));
        btnParametres.addActionListener(new EcouteurBoutonNavigation("parametre"));
    }

    /**
     * Ajoute le logo CIUP en haut du panel.
     *
     * @param contraintes Les contraintes de placement du composant
     */
    private void ajouterLogoCIUP(GridBagConstraints contraintes) {
        try {
            URL urlLogo = getClass().getResource("/images/ciup.png");
            if (urlLogo != null) {
                BufferedImage image = ImageIO.read(urlLogo);
                Image imageRedimensionnee = image.getScaledInstance(234, 86, Image.SCALE_SMOOTH);
                JLabel labelLogo = new JLabel(new ImageIcon(imageRedimensionnee));

                contraintes.gridy = 0;
                add(labelLogo, contraintes);
            } else {
                System.err.println("Erreur: Logo CIUP introuvable - " + urlLogo);
            }
        } catch (Exception ex) {
            System.err.println("Erreur lors du chargement du logo CIUP: " + ex);
        }
    }

    /**
     * Positionne les boutons dans le panel avec les bonnes contraintes.
     *
     * @param contraintes Les contraintes de placement des boutons
     */
    private void configurerPositionBoutons(GridBagConstraints contraintes) {
        contraintes.weighty = 1;

        ajouterBouton(contraintes, btnEtudiants, 1);
        ajouterBouton(contraintes, btnListeAttente, 2);
        ajouterBouton(contraintes, btnEvenements, 3);

        // Espace vide expansible
        contraintes.gridy = 4;
        contraintes.weighty = 5;
        add(new JLabel(), contraintes);

        ajouterBouton(contraintes, btnMaisons, 5);
        ajouterBouton(contraintes, btnParametres, 6);
    }

    /**
     * Ajoute un bouton de navigation au panel.
     *
     * @param contraintes Les contraintes de placement
     * @param bouton      Le bouton à ajouter
     * @param position    La position Y du bouton
     */
    private void ajouterBouton(GridBagConstraints contraintes, JButton bouton, int position) {
        contraintes.gridy = position;
        contraintes.weighty = 1;
        add(bouton, contraintes);
    }
}
