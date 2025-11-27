package vues;

import javax.swing.*;
import java.awt.*;
import modeles.MaisonResidentielle;
import modeles.Directeur;
import modeles.RestosU;
import controleurs.EcouteurSupprimerMaison;

/**
 * Fenêtre affichant les détails d'une maison résidentielle.
 * <p>
 * Cette classe permet aux utilisateurs de consulter les informations principales
 * d'une maison résidentielle, notamment son directeur, sa localisation GPS,
 * son nombre de chambres et ses restaurants universitaires.
 * </p>
 * 
 * @author EL MOKHTARI BILAL
 */
public class VueDetailsMaison extends JDialog {

    // ------------------------------------
    // ATTRIBUTS
    // ------------------------------------
    private JButton btnSupprimer; // Bouton dédié à la suppression

    // ------------------------------------
    // CONSTRUCTEUR
    // ------------------------------------
    /**
     * Constructeur affichant les détails d'une maison résidentielle.
     * 
     * @param owner  La fenêtre parente
     * @param maison La maison résidentielle à afficher
     * @param modele Le modèle CIUP
     * @param vue    La vue principale permettant la suppression
     */
    public VueDetailsMaison(Frame owner, MaisonResidentielle maison, modeles.CIUP modele, VueAccueil vue) {
        super(owner, "Détails de la Maison Residentielle", true);
        setLayout(new BorderLayout(10, 10));

        initialiserPanelDetails(maison);
        initialiserPanelBoutons(owner, maison, modele, vue);

        setSize(500, 400);
        setLocationRelativeTo(owner);
    }

    // ------------------------------------
    // MÉTHODES D'INITIALISATION
    // ------------------------------------
    /**
     * Initialise le panneau contenant les informations détaillées de la maison.
     *
     * @param maison La maison résidentielle associée
     */
    private void initialiserPanelDetails(MaisonResidentielle maison) {
        JPanel panelDetails = new JPanel(new GridLayout(0, 2, 5, 5));

        panelDetails.add(new JLabel("Nom :"));
        panelDetails.add(new JLabel(maison.getNom()));

        panelDetails.add(new JLabel("GPS X :"));
        panelDetails.add(new JLabel(String.valueOf(maison.getGpsX())));

        panelDetails.add(new JLabel("GPS Y :"));
        panelDetails.add(new JLabel(String.valueOf(maison.getGpsY())));

        panelDetails.add(new JLabel("Nb Chambres :"));
        panelDetails.add(new JLabel(String.valueOf(maison.getNbChambres())));

        panelDetails.add(new JLabel("Nationalité :"));
        panelDetails.add(new JLabel(maison.getNationalite()));

        panelDetails.add(new JLabel("Directeur :"));
        if (maison.getDirecteur() != null) {
            Directeur d = maison.getDirecteur();
            panelDetails.add(new JLabel(d.getNom() + " " + d.getPrenom()));
        } else {
            panelDetails.add(new JLabel("Non défini"));
        }

        panelDetails.add(new JLabel("Nb RestosU :"));
        panelDetails.add(new JLabel(String.valueOf(maison.getRestosU().size())));

        add(panelDetails, BorderLayout.CENTER);
    }

    /**
     * Initialise le panneau contenant les boutons d'action.
     *
     * @param owner  La fenêtre parente
     * @param maison La maison résidentielle associée
     * @param modele Le modèle CIUP
     * @param vue    La vue principale permettant la suppression
     */
    private void initialiserPanelBoutons(Frame owner, MaisonResidentielle maison, modeles.CIUP modele, VueAccueil vue) {
        JPanel panelSouth = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        // Bouton Fermer
        JButton btnFermer = new JButton("Fermer");
        btnFermer.addActionListener(e -> dispose());
        panelSouth.add(btnFermer);

        // Bouton Supprimer
        btnSupprimer = new JButton("Supprimer la Maison");
        btnSupprimer.setActionCommand("SUPPRIMER_MAISON");
        btnSupprimer.addActionListener(new EcouteurSupprimerMaison(modele, vue, maison, this));
        panelSouth.add(btnSupprimer);

        // Bouton Consulter les restaurants universitaires associés à la maison
        JButton btnConsulterRestosU = new JButton("Consulter Restos U");
        btnConsulterRestosU.addActionListener(e -> afficherRestosU(owner, maison));
        panelSouth.add(btnConsulterRestosU);

        add(panelSouth, BorderLayout.SOUTH);
    }

    // ------------------------------------
    // MÉTHODES DE CONSULTATION
    // ------------------------------------
    /**
     * Affiche les restaurants universitaires associés à la maison dans une fenêtre séparée.
     * 
     * @param owner  La fenêtre parente
     * @param maison La maison résidentielle associée
     */
    private void afficherRestosU(Frame owner, MaisonResidentielle maison) {
        JDialog dialogRestosU = new JDialog(owner, "Restos U de la Maison", true);
        dialogRestosU.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        java.util.List<RestosU> restos = maison.getRestosU();
        if (!restos.isEmpty()) {
            // Affichage du premier RestosU trouvé
            VueRestoU vueRestoU = new VueRestoU(restos.get(0));
            new controleurs.RestoU(restos.get(0), vueRestoU);
            dialogRestosU.getContentPane().add(vueRestoU);
            dialogRestosU.setSize(800, 600);
            dialogRestosU.setLocationRelativeTo(owner);
            dialogRestosU.setVisible(true);
        } else {
            JOptionPane.showMessageDialog(owner, "Aucun Restos U n'est associé à cette maison.");
        }
    }
}
