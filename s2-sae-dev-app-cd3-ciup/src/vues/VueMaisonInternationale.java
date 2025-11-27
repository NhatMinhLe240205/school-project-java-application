package vues;

import modeles.*;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

/**
 * Vue permettant d'afficher la maison internationale de la CIUP.
 * <p>
 * Cette classe représente graphiquement la maison internationale, 
 * affichant son image, son nom et une description associée.
 * </p>
 * 
 * @author EL MOKHTARI BILAL
 */
public class VueMaisonInternationale extends JPanel {

    // ------------------------------------
    // ATTRIBUTS
    // ------------------------------------
    /** Maison internationale associée */
    private MaisonInternationale maison;
    /** Label pour afficher l'image de la maison */
    private JLabel labelImage;
    /** Label affichant le titre de la maison */
    private JLabel labelTitre;
    /** Zone de texte affichant la description de la maison */
    private JTextArea textDescription;

    // ------------------------------------
    // CONSTRUCTEUR
    // ------------------------------------
    /**
     * Constructeur permettant d'afficher une maison internationale.
     *
     * @param maison      La maison internationale à afficher
     * @param cheminImage Le chemin vers l'image de la maison
     * @param description La description de la maison
     */
    public VueMaisonInternationale(MaisonInternationale maison, String cheminImage, String description) {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Configuration des composants
        this.maison = maison;

        configurerImage(cheminImage);
        configurerTitre(maison.getNom());
        configurerDescription(description);

        // Ajout des composants au panneau
        ajouterComposants();
    }

    // ------------------------------------
    // MÉTHODES D'INITIALISATION
    // ------------------------------------
    /**
     * Configure l'affichage de l'image de la maison.
     *
     * @param chemin Le chemin vers l'image à afficher
     */
    private void configurerImage(String chemin) {
        try {
            BufferedImage imageOriginale = ImageIO.read(new File(chemin));
            Image imageRedimensionnee = imageOriginale.getScaledInstance(200, 150, Image.SCALE_SMOOTH);
            labelImage = new JLabel(new ImageIcon(imageRedimensionnee));
            labelImage.setAlignmentX(Component.CENTER_ALIGNMENT);
        } catch (Exception e) {
            labelImage = new JLabel(""); 
        }
    }

    /**
     * Configure l'affichage du titre de la maison.
     *
     * @param titre Le titre de la maison
     */
    private void configurerTitre(String titre) {
        labelTitre = new JLabel(titre);
        labelTitre.setFont(new Font("Arial", Font.BOLD, 16));
        labelTitre.setForeground(new Color(0, 100, 0)); // Vert foncé
        labelTitre.setAlignmentX(Component.CENTER_ALIGNMENT);
    }

    /**
     * Configure l'affichage de la description de la maison.
     *
     * @param description La description de la maison
     */
    private void configurerDescription(String description) {
        textDescription = new JTextArea(description);
        textDescription.setLineWrap(true);
        textDescription.setWrapStyleWord(true);
        textDescription.setEditable(false);
        textDescription.setFont(new Font("Arial", Font.PLAIN, 12));
    }

    /**
     * Ajoute les composants au panneau.
     */
    private void ajouterComposants() {
        add(labelImage);
        add(Box.createRigidArea(new Dimension(0, 10)));
        add(labelTitre);
        add(Box.createRigidArea(new Dimension(0, 5)));
        add(new JScrollPane(textDescription));
    }

    // ------------------------------------
    // GETTER
    // ------------------------------------
    /**
     * Retourne la maison internationale associée à la vue.
     *
     * @return La maison internationale
     */
    public MaisonInternationale getMaison() {
        return maison;
    }
}
