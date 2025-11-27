package vues;

import java.awt.Dimension;
import java.awt.Image;
import java.awt.Insets;
import java.net.URL;
import javax.imageio.ImageIO;
import javax.swing.*;

/**
 * Bouton personnalisé pour la navigation latérale.
 * <p>
 * Peut contenir une icône et/ou du texte.
 * </p>
 * 
 * @author LI SONG
 */
public class BoutonNavigation extends JButton {

    // ------------------------------------
    // ATTRIBUTS
    // ------------------------------------
    private Image image;
    private JLabel labelTexte;
    
    // Dimensions par défaut
    private static final int LARGEUR_ICONE = 30;
    private static final int HAUTEUR_ICONE = 30;
    private static final int MARGE = 10;

    // ------------------------------------
    // CONSTRUCTEUR
    // ------------------------------------
    /**
     * Constructeur avec texte et icône.
     * 
     * @param texte           Le texte à afficher
     * @param nomFichierImage Le nom du fichier image dans le dossier /images
     */
    public BoutonNavigation(String texte, String nomFichierImage) {
        super();
        initialiserBoutonAvecTexteEtIcone(texte, nomFichierImage);
    }

    /**
     * Constructeur avec icône seulement.
     * 
     * @param nomFichierImage Le nom du fichier image dans le dossier /images
     */
    public BoutonNavigation(String nomFichierImage) {
        super();
        initialiserBoutonAvecIcone(nomFichierImage);
    }

    // ------------------------------------
    // METHODES
    // ------------------------------------
    /**
     * Initialise un bouton avec texte et icône.
     * 
     * @param texte       Le texte à afficher
     * @param nomFichier  Le nom du fichier image
     */
    private void initialiserBoutonAvecTexteEtIcone(String texte, String nomFichier) {
        labelTexte = new JLabel(texte);
        add(labelTexte);
        chargerEtConfigurerIcone(nomFichier, true);
    }

    /**
     * Initialise un bouton avec icône seulement.
     * 
     * @param nomFichier Nom du fichier image
     */
    private void initialiserBoutonAvecIcone(String nomFichier) {
        chargerEtConfigurerIcone(nomFichier, false);
    }

    /**
     * Charge l'icône et configure l'apparence du bouton.
     * 
     * @param nomFichier Nom du fichier image
     * @param avecTexte  Si le bouton doit accommoder du texte
     */
    private void chargerEtConfigurerIcone(String nomFichier, boolean avecTexte) {
        try {
            URL url = getClass().getResource("/images/" + nomFichier);
            System.out.println("Chargement image: " + url);

            if (url != null) {
                image = ImageIO.read(url);
                Image imageRedimensionnee = image.getScaledInstance(LARGEUR_ICONE, HAUTEUR_ICONE, Image.SCALE_SMOOTH);
                setIcon(new ImageIcon(imageRedimensionnee));

                if (avecTexte) {
                    configurerBoutonAvecTexte();
                } else {
                    setPreferredSize(new Dimension(LARGEUR_ICONE, HAUTEUR_ICONE));
                }

                appliquerStyleMinimaliste();
                repaint();
            } else {
                System.err.println("Erreur: Image non trouvée - " + url);
            }
        } catch (Exception ex) {
            System.out.println("Erreur chargement image: " + ex);
        }
    }

    /**
     * Configure le bouton pour afficher du texte et une icône.
     */
    private void configurerBoutonAvecTexte() {
        setHorizontalTextPosition(SwingConstants.LEADING); // Texte à gauche
        setHorizontalAlignment(SwingConstants.TRAILING); // Icône à droite
        setIconTextGap(5);
        setPreferredSize(new Dimension(LARGEUR_ICONE + MARGE * 14, HAUTEUR_ICONE + MARGE));
    }

    /**
     * Applique un style minimaliste au bouton.
     */
    private void appliquerStyleMinimaliste() {
        setBorderPainted(false); // Pas de bordure
        setContentAreaFilled(false); // Pas de fond
        setOpaque(false); // Transparent
        setBorder(null); // Aucune bordure
        setMargin(new Insets(0, 0, 0, 0)); // Pas de marge
    }
}
