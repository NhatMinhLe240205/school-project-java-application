package vues;

import modeles.*;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

/**
 * Vue permettant d'afficher les maisons de la CIUP.
 * <p>
 * Cette classe représente une maison résidentielle sous forme de panneau graphique,
 * affichant son image, son nom, sa nationalité et une description.
 * </p>
 * 
 * @author EL MOKHTARI BILAL
 */
public class VueMaison extends JPanel {

    // ------------------------------------
    // ATTRIBUTS
    // ------------------------------------
    /** Maison résidentielle associée */
    private MaisonResidentielle maison;
    /** Label pour afficher l'image de la maison */
    private JLabel labelImage;
    /** Label affichant le titre de la maison */
    private JLabel labelTitre;
    /** Label affichant la nationalité de la maison */
    private JLabel labelNationalite;
    /** Zone de texte affichant la description de la maison */
    private JTextArea textDescription;

    // ------------------------------------
    // CONSTRUCTEUR
    // ------------------------------------
    /**
     * Constructeur permettant d'afficher une maison résidentielle avec une image et une description.
     *
     * @param maison      La maison résidentielle à afficher
     * @param cheminImage Le chemin vers l'image de la maison
     * @param description La description de la maison
     */
    public VueMaison(MaisonResidentielle maison, String cheminImage, String description) {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Configuration des composants
        this.maison = maison;

        configurerImage(cheminImage);
        configurerTitre(maison.getNom());
        configurerDescription(description);
        configurerNationalite(maison.getNationalite());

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
            labelImage = new JLabel("Image non trouvée");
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
        labelTitre.setAlignmentX(Component.CENTER_ALIGNMENT);
    }

    /**
     * Configure l'affichage de la nationalité de la maison.
     *
     * @param nationalite La nationalité associée à la maison
     */
    private void configurerNationalite(String nationalite) {
        labelNationalite = new JLabel(nationalite);
        labelNationalite.setFont(new Font("Arial", Font.ITALIC, 12));
        labelNationalite.setAlignmentX(Component.CENTER_ALIGNMENT);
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
        textDescription.setBackground(getBackground());

        // Ajuster la taille de la zone de texte
        textDescription.setColumns(2);
        textDescription.setRows(2);
    }

    /**
     * Ajoute les composants au panneau.
     */
    private void ajouterComposants() {
        add(labelImage);
        add(Box.createRigidArea(new Dimension(0, 10)));
        add(labelTitre);
        add(labelNationalite);
        add(Box.createRigidArea(new Dimension(0, 5)));
        add(new JScrollPane(textDescription));
    }

    // ------------------------------------
    // GETTER
    // ------------------------------------
    /**
     * Retourne la maison résidentielle associée à la vue.
     *
     * @return La maison résidentielle
     */
    public MaisonResidentielle getMaison() {
        return maison;
    }
}
