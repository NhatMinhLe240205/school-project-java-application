package vues;

import javax.swing.*;
import java.awt.*;
import modeles.CIUP;

/**
 * Fenêtre de création d'une maison résidentielle.
 * <p>
 * Cette classe permet aux utilisateurs d'entrer les informations
 * nécessaires à l'ajout d'une nouvelle maison dans le modèle CIUP.
 * </p>
 * 
 * @author EL MOKHTARI BILAL
 */
public class VueCreationMaison extends JDialog {

    // ------------------------------------
    // ATTRIBUTS
    // ------------------------------------
    private JTextField tfNom;
    private JTextField tfGpsX;
    private JTextField tfGpsY;
    private JTextField tfNbChambres;
    private JTextField tfNationalite;
    private JTextField tfDirecteurNom;
    private JTextField tfDirecteurPrenom;

    private JButton btnValider;
    private JButton btnAnnuler;
    private boolean validated = false;

    // ------------------------------------
    // CONSTRUCTEUR
    // ------------------------------------
    /**
     * Constructeur de la fenêtre de création d'une maison.
     *
     * @param parentFrame La fenêtre parente
     * @param modele      Le modèle CIUP contenant la liste des maisons
     */
    public VueCreationMaison(Frame parentFrame, CIUP modele) {
        super(parentFrame, "Créer une nouvelle Maison", true);
        setLayout(new BorderLayout(10, 10));

        initialiserFormulaire();
        initialiserBoutons(parentFrame);
    }

    // ------------------------------------
    // MÉTHODES
    // ------------------------------------
    /**
     * Initialise le formulaire de création de maison.
     */
    private void initialiserFormulaire() {
        JPanel panelForm = new JPanel(new GridLayout(0, 2, 5, 5));

        panelForm.add(new JLabel("Nom :"));
        tfNom = new JTextField();
        panelForm.add(tfNom);

        panelForm.add(new JLabel("GPS X :"));
        tfGpsX = new JTextField();
        panelForm.add(tfGpsX);

        panelForm.add(new JLabel("GPS Y :"));
        tfGpsY = new JTextField();
        panelForm.add(tfGpsY);

        panelForm.add(new JLabel("Nb Chambres :"));
        tfNbChambres = new JTextField();
        panelForm.add(tfNbChambres);

        panelForm.add(new JLabel("Nationalité :"));
        tfNationalite = new JTextField();
        panelForm.add(tfNationalite);

        panelForm.add(new JLabel("Directeur - Nom :"));
        tfDirecteurNom = new JTextField();
        panelForm.add(tfDirecteurNom);

        panelForm.add(new JLabel("Directeur - Prénom :"));
        tfDirecteurPrenom = new JTextField();
        panelForm.add(tfDirecteurPrenom);

        add(panelForm, BorderLayout.CENTER);
    }

    /**
     * Initialise les boutons Valider et Annuler.
     *
     * @param parentFrame La fenêtre parente
     */
    private void initialiserBoutons(Frame parentFrame) {
        JPanel panelButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnValider = new JButton("Valider");
        btnAnnuler = new JButton("Annuler");

        panelButtons.add(btnValider);
        panelButtons.add(btnAnnuler);
        add(panelButtons, BorderLayout.SOUTH);

        btnValider.addActionListener(e -> {
            if (validerChamps()) {
                validated = true;
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Veuillez remplir correctement tous les champs.\n(Vérifiez les valeurs numériques)",
                        "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Modification effectuée ici : lors de l'annulation, validated doit être false.
        btnAnnuler.addActionListener(e -> {
            validated = false;
            dispose();
        });

        pack();
        setLocationRelativeTo(parentFrame);
    }

    /**
     * Vérifie que tous les champs ont été correctement remplis.
     * 
     * @return true si les données sont valides, false sinon
     */
    private boolean validerChamps() {
        if (tfNom.getText().trim().isEmpty() || tfGpsX.getText().trim().isEmpty() || tfGpsY.getText().trim().isEmpty()
                || tfNbChambres.getText().trim().isEmpty() || tfNationalite.getText().trim().isEmpty()
                || tfDirecteurNom.getText().trim().isEmpty() || tfDirecteurPrenom.getText().trim().isEmpty()) {
            return false;
        }
        try {
            Double.parseDouble(tfGpsX.getText().trim());
            Double.parseDouble(tfGpsY.getText().trim());
            Integer.parseInt(tfNbChambres.getText().trim());
        } catch (NumberFormatException ex) {
            return false;
        }
        return true;
    }

    // ------------------------------------
    // GETTERS
    // ------------------------------------
    /**
     * Retourne l'état de validation du formulaire.
     * 
     * @return true si l'utilisateur a validé, false sinon
     */
    public boolean isValidated() {
        return validated;
    }

    /**
     * Retourne le nom de la maison.
     * 
     * @return le nom de la maison
     */
    public String getNom() {
        return tfNom.getText().trim();
    }

    /**
     * Retourne la coordonnée GPS X.
     * 
     * @return la coordonnée GPS X
     */
    public double getGpsX() {
        return Double.parseDouble(tfGpsX.getText().trim());
    }

    /**
     * Retourne la coordonnée GPS Y.
     * 
     * @return la coordonnée GPS Y
     */
    public double getGpsY() {
        return Double.parseDouble(tfGpsY.getText().trim());
    }

    /**
     * Retourne le nombre de chambres de la maison.
     * 
     * @return le nombre de chambres
     */
    public int getNbChambres() {
        return Integer.parseInt(tfNbChambres.getText().trim());
    }

    /**
     * Retourne la nationalité associée à la maison.
     * 
     * @return la nationalité
     */
    public String getNationalite() {
        return tfNationalite.getText().trim();
    }

    /**
     * Retourne le nom du directeur.
     * 
     * @return le nom du directeur
     */
    public String getDirecteurNom() {
        return tfDirecteurNom.getText().trim();
    }

    /**
     * Retourne le prénom du directeur.
     * 
     * @return le prénom du directeur
     */
    public String getDirecteurPrenom() {
        return tfDirecteurPrenom.getText().trim();
    }
}
