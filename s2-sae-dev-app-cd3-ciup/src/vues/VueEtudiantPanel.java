package vues;

import modeles.Etudiant;
import modeles.MaisonResidentielle;
import controleurs.*;
import javax.swing.*;
import java.awt.*;

/**
 * Panel affichant les détails d'un étudiant.
 * <p>
 * Cette classe affiche les informations principales d'un étudiant,
 * telles que son nom, sa date de naissance, sa nationalité et ses détails académiques.
 * Elle permet également de modifier ou supprimer un étudiant.
 * </p>
 * 
 * @author LE NHAT MINH
 */
public class VueEtudiantPanel extends JPanel {

    // ------------------------------------
    // CONSTANTES D'ACTION
    // ------------------------------------
    /** Action pour supprimer un étudiant */
    public static final String ACTION_SUPPRIME_ETUDIANT = "SUPPRIME";
    /** Action pour modifier un étudiant */
    public static final String ACTION_MODIFIE_ETUDIANT = "MODIFIE";

    // ------------------------------------
    // ATTRIBUTS
    // ------------------------------------
    private Etudiant _etudiant;

    private JLabel numEtudiant;
    private JLabel nomEtudiant;
    private JLabel naissanceEtudiant;
    private JLabel nationalite;
    private JLabel residence;
    private JLabel chambre;
    private JLabel niveau;
    private JLabel formation;

    private JButton btnSuprime;
    private JButton btnModifie;

    // ------------------------------------
    // CONSTRUCTEUR
    // ------------------------------------
    /**
     * Constructeur affichant les détails de l'étudiant.
     *
     * @param etudiant L'étudiant dont les informations seront affichées
     */
    public VueEtudiantPanel(Etudiant etudiant) {
        _etudiant = etudiant;

        setLayout(new FlowLayout(FlowLayout.CENTER));
        setBorder(BorderFactory.createLineBorder(Color.black));
        setBackground(Color.CYAN);

        initialiserComposants();
    }

    // ------------------------------------
    // MÉTHODES
    // ------------------------------------
    /**
     * Initialise l'affichage des composants.
     */
    private void initialiserComposants() {
        JPanel wrapper = new JPanel(new BorderLayout());
        add(wrapper);

        creerBoutons();
        creerLabels();

        // ---- Ajout des labels ----//
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.PAGE_AXIS));
        infoPanel.add(numEtudiant);
        infoPanel.add(nomEtudiant);
        infoPanel.add(naissanceEtudiant);
        infoPanel.add(nationalite);
        infoPanel.add(residence);
        infoPanel.add(chambre);
        infoPanel.add(niveau);
        infoPanel.add(formation);
        infoPanel.setBackground(Color.CYAN);

        JPanel btnPanel = new JPanel();
        btnPanel.setLayout(new BoxLayout(btnPanel, BoxLayout.Y_AXIS));
        btnPanel.add(btnSuprime);
        btnPanel.add(btnModifie);
        btnPanel.setBackground(Color.CYAN);

        wrapper.add(infoPanel, BorderLayout.WEST);
        wrapper.add(btnPanel, BorderLayout.EAST);
    }

    /**
     * Initialise et configure les boutons.
     */
    private void creerBoutons() {
        btnSuprime = new JButton("Supprime");
        btnModifie = new JButton("Modifie");

        btnSuprime.setFont(new Font("Arial", Font.PLAIN, 10));
        btnModifie.setFont(new Font("Arial", Font.PLAIN, 10));

        Dimension btnSize = new Dimension(75, 30);
        btnSuprime.setPreferredSize(btnSize);
        btnModifie.setPreferredSize(btnSize);

        btnSuprime.setActionCommand(ACTION_SUPPRIME_ETUDIANT);
        btnModifie.setActionCommand(ACTION_MODIFIE_ETUDIANT);
    }

    /**
     * Initialise et configure les labels.
     */
    private void creerLabels() {
        numEtudiant = new JLabel("   No" + _etudiant.getId() + "   ");
        nomEtudiant = new JLabel("   Nom : " + _etudiant.getPrenom() + " " + _etudiant.getNom() + "   ");
        naissanceEtudiant = new JLabel("   Naissance : " + _etudiant.getDateNaissance() + "   ");
        nationalite = new JLabel("   Nationalité : " + _etudiant.getNationalite() + "   ");
        residence = new JLabel("   Résidence : " + _etudiant.getMaison().getNom() + "   ");
        chambre = new JLabel("   Chambre : " + _etudiant.getChambre() + "   ");
        niveau = new JLabel("   Niveau : " + _etudiant.getNiveau() + "   ");
        formation = new JLabel("   Formation : " + _etudiant.getFormation() + "   ");

        Font lblFont = new Font("Arial", Font.PLAIN, 12);
        naissanceEtudiant.setFont(lblFont);
        nationalite.setFont(lblFont);
        residence.setFont(lblFont);
        chambre.setFont(lblFont);
        niveau.setFont(lblFont);
        formation.setFont(lblFont);
    }

    /**
     * Met à jour l'affichage des informations de l'étudiant.
     */
    public void redraw() {
        numEtudiant.setText("   No" + _etudiant.getId() + "   ");
        nomEtudiant.setText("   Nom : " + _etudiant.getPrenom() + " " + _etudiant.getNom() + "   ");
        naissanceEtudiant.setText("   Naissance : " + _etudiant.getDateNaissance() + "   ");
        nationalite.setText("   Nationalité : " + _etudiant.getNationalite() + "   ");
        residence.setText("   Résidence : " + _etudiant.getMaison().getNom() + "   ");
        chambre.setText("   Chambre : " + _etudiant.getChambre() + "   ");
        niveau.setText("   Niveau : " + _etudiant.getNiveau() + "   ");
        formation.setText("   Formation : " + _etudiant.getFormation() + "   ");
    }

    // ------------------------------------
    // GETTERS
    // ------------------------------------
    /**
     * Retourne le bouton permettant de supprimer l'étudiant.
     *
     * @return le bouton de suppression
     */
    public JButton getBtnSuprime() {
        return btnSuprime;
    }

    /**
     * Retourne le bouton permettant de modifier l'étudiant.
     *
     * @return le bouton de modification
     */
    public JButton getBtnModifie() {
        return btnModifie;
    }
}
