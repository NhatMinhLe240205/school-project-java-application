package ciup;

import java.awt.Color;
import java.awt.Component;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import java.io.File;
import java.io.FileInputStream;
import java.io.ObjectInputStream;

import modeles.*;
import vues.*;
import controleurs.*;

/**
 * Première fenêtre de l'application (pattern Singleton).
 * <p>
 * Cette classe gère l'affichage principal et la navigation
 * au sein des différentes vues.
 * </p>
 * 
 * @author EL MOKHTARI BILAL
 */
public class ApplicationCIUP {
    private static final String CHEMIN_FICHIER = "ciup.dat";

    // ------------------------------------
    // ATTRIBUTS
    // ------------------------------------
    private static ApplicationCIUP instance; // Singleton

    private JPanel panelContenuDroit;
    private Component contenuActuel;
    private GridBagConstraints contraintesContenu;
    private Maison maisonActuelle;
    private CIUP ciup;
    private PanelBout panelBout;
    private JPanel accueil;

    // ------------------------------------
    // CONSTRUCTEUR
    // ------------------------------------
    /**
     * Constructeur privé pour le Singleton.
     * Initialise le modèle et l'interface principale.
     */
    private ApplicationCIUP() {
        ciup = loadSerializedCIUP(CHEMIN_FICHIER);
        accueil = new VueAccueil(ciup);
        initialiserFenetrePrincipale();
    }

    // ------------------------------------
    // METHODES
    // ------------------------------------
    /**
     * Configure et initialise la fenêtre principale de l'application.
     */
    private void initialiserFenetrePrincipale() {
        JFrame fenetre = new JFrame("Système de gestion");
        JPanel conteneurPrincipal = new JPanel(new GridBagLayout());
        GridBagConstraints contraintesPrincipales = new GridBagConstraints();
        contraintesPrincipales.fill = GridBagConstraints.BOTH;
        contraintesPrincipales.weighty = 2;

        // Ajout du panneau de navigation à gauche
        contraintesPrincipales.gridx = 1;
        conteneurPrincipal.add(PanelNavigationGauche.getInstance(), contraintesPrincipales);

        // Initialisation de la zone de contenu à droite
        initialiserZoneContenuDroit();

        // Ajout du panneau de contenu déroulant
        contraintesPrincipales.gridx = 2;
        contraintesPrincipales.weightx = 2;
        JScrollPane contenuDroitDeroulant = new JScrollPane(panelContenuDroit);
        contenuDroitDeroulant.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        contenuDroitDeroulant.getVerticalScrollBar().setUnitIncrement(20);
        conteneurPrincipal.add(contenuDroitDeroulant, contraintesPrincipales);

        fenetre.add(conteneurPrincipal);
        fenetre.setSize(1280, 800);
        fenetre.setVisible(true);
        fenetre.setResizable(true);

        setContenu(accueil);
    }

    /**
     * Configure la zone de contenu à droite.
     */
    private void initialiserZoneContenuDroit() {
        panelContenuDroit = new JPanel(new GridBagLayout());
        contenuActuel = accueil;
        contraintesContenu = new GridBagConstraints();
        contenuActuel.setBackground(Color.WHITE);
        contraintesContenu.fill = GridBagConstraints.BOTH;

        // Ajout du panel des options
        panelBout = PanelBout.getInstance();
        contraintesContenu.gridy = 0;
        contraintesContenu.weightx = 10;
        contraintesContenu.weighty = 0.5;
        panelContenuDroit.add(panelBout, contraintesContenu);

        // Ajout du contenu principal
        contraintesContenu.gridy = 2;
        contraintesContenu.weighty = 10;
        panelContenuDroit.add(contenuActuel, contraintesContenu);
    }

    /**
     * Change le composant affiché dans la zone droite.
     * 
     * @param nouveauContenu Le nouveau composant à afficher
     */
    public void setContenu(Component nouveauContenu) {
        panelContenuDroit.remove(contenuActuel);
        contenuActuel = nouveauContenu;
        panelContenuDroit.add(contenuActuel, contraintesContenu);
        panelContenuDroit.revalidate();
        panelContenuDroit.repaint();
    }

    /**
     * Met à jour certains composants pour rafraîchir l'affichage.
     */
    public void update() {
        panelBout.update();
    }

    /**
     * Charge le modèle CIUP depuis un fichier sérialisé.
     * 
     * @param filePath Le chemin vers le fichier de données
     * @return Le modèle CIUP chargé
     */
    private static CIUP loadSerializedCIUP(String filePath) {
        CIUP ciup;
        File file = new File("ciup.dat");
        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                ciup = (CIUP) ois.readObject();
            } catch (Exception e) {
                e.printStackTrace();
                ciup = FactoryCIUP.creerCIUP();
            }
        } else {
            ciup = FactoryCIUP.creerCIUP();
        }
        return ciup;
    }

    /**
     * Méthode principale qui lance l'application.
     * 
     * @param args Arguments de la ligne de commande (non utilisés)
     */
    public static void main(String[] args) {
        ApplicationCIUP fenetre = ApplicationCIUP.getInstance();
        fenetre.setMaison(3);
    }

    // ------------------------------------
    // GETTERS
    // ------------------------------------
    /**
     * Renvoie l'instance unique de ApplicationCIUP (Singleton).
     * 
     * @return L'instance de l'application
     */
    public static ApplicationCIUP getInstance() {
        if (instance == null) {
            instance = new ApplicationCIUP();
        }
        return instance;
    }

    /**
     * Renvoie la maison actuellement affichée dans l'application.
     * 
     * @return La maison courante
     */
    public Maison getMaison() {
        return maisonActuelle;
    }

    /**
     * Renvoie la vue d'accueil utilisée dans l'application.
     * 
     * @return La vue d'accueil
     */
    public VueAccueil getAccueil() {
        return (VueAccueil) this.accueil;
    }

    /**
     * Accesseur du modèle CIUP.
     * 
     * @return Le modèle CIUP de l'application
     */
    public CIUP getCIUP() {
        return this.ciup;
    }

    // ------------------------------------
    // SETTERS
    // ------------------------------------
    /**
     * Met à jour le modèle CIUP et la maison actuelle associée.
     * 
     * @param ciup Le nouveau modèle à utiliser
     */
    public void setCIUP(CIUP ciup) {
        this.ciup = ciup;
        maisonActuelle = ciup.getMaison(1);
        update();
    }

    /**
     * Sélectionne une maison via son identifiant et met à jour l'affichage.
     * 
     * @param idMaison L'identifiant de la maison à afficher
     */
    public void setMaison(int idMaison) {
        maisonActuelle = ciup.getMaison(idMaison);
        update();
    }
}
