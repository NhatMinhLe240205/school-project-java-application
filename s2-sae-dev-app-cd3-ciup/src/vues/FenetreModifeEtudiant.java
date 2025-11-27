package vues;

import modeles.MaisonResidentielle;
import modeles.Etudiant;
import javax.swing.*;
import java.awt.*;

/**
 * Fenêtre permettant de modifier les informations d'un étudiant.
 * <p>
 * Cette classe affiche un formulaire contenant les données de l'étudiant,
 * permettant leur modification puis leur mise à jour.
 * </p>
 * 
 * @author LE NHAT MINH
 */
public class FenetreModifeEtudiant extends JPanel {

    // ------------------------------------
    // ATTRIBUTS
    // ------------------------------------
    private JFrame addWindow;
    private Etudiant _etudiant;
    private VueEtudiantPanel _vue;

    private JTextField nomField;
    private JTextField prenomField;
    private JTextField jourField;
    private JComboBox<Integer> moisBox;
    private JTextField anneeField;
    private JTextField nationaliteField;
    private JComboBox<String> niveauBox;
    private JTextField formationField;
    private JTextField chambreField;
    private JButton btnModifie;

    // ------------------------------------
    // CONSTRUCTEUR
    // ------------------------------------
    /**
     * Constructeur de la fenêtre de modification d'étudiant.
     *
     * @param etudiant L'étudiant dont les informations doivent être modifiées
     * @param vue      La vue associée au panneau étudiant
     */
    public FenetreModifeEtudiant(Etudiant etudiant, VueEtudiantPanel vue) {
        initialiserFenetre();
        _etudiant = etudiant;
        _vue = vue;

        creerChampsSaisie();
        configurerDisposition();
        ajouterActionBoutonModification();
    }

    // ------------------------------------
    // METHODES
    // ------------------------------------
    /**
     * Initialise la fenêtre principale.
     */
    private void initialiserFenetre() {
        addWindow = new JFrame("Modification Étudiant");
        addWindow.setSize(400, 600);
        addWindow.setResizable(false);
        addWindow.setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        addWindow.add(this);
        addWindow.setVisible(true);
    }

    /**
     * Crée tous les champs de saisie du formulaire et les remplit avec les valeurs existantes.
     */
    private void creerChampsSaisie() {
        nomField = new JTextField(_etudiant.getNom(), 20);
        prenomField = new JTextField(_etudiant.getPrenom(), 20);
        jourField = new JTextField(String.valueOf(_etudiant.getJourNaissance()), 2);
        moisBox = new JComboBox<>(new Integer[] { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12 });
        moisBox.setSelectedItem(_etudiant.getMoisNaissance());
        anneeField = new JTextField(String.valueOf(_etudiant.getAnneeNaissance()), 4);
        nationaliteField = new JTextField(_etudiant.getNationalite(), 20);
        niveauBox = new JComboBox<>(new String[] { "Bac+1", "Bac+2", "Bac+3", "Bac+4", "Bac+5", "Bac+6", "Bac+7", "Bac+8" });
        niveauBox.setSelectedItem(_etudiant.getNiveau());
        formationField = new JTextField(_etudiant.getFormation(), 20);
        chambreField = new JTextField(_etudiant.getChambre(), 20);
        btnModifie = new JButton("Modifier");
    }

    /**
     * Configure la disposition et ajoute les champs au panneau.
     */
    private void configurerDisposition() {
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new BoxLayout(inputPanel, BoxLayout.PAGE_AXIS));

        inputPanel.add(creerChamp("Nom", nomField));
        inputPanel.add(creerChamp("Prénom", prenomField));

        // Date de naissance
        inputPanel.add(new JLabel("Date de naissance : "));
        JPanel datePanel = new JPanel();
        datePanel.add(new JLabel("Jour"));
        datePanel.add(jourField);
        datePanel.add(new JLabel("Mois"));
        datePanel.add(moisBox);
        datePanel.add(new JLabel("Année"));
        datePanel.add(anneeField);
        inputPanel.add(datePanel);

        inputPanel.add(creerChamp("Nationalité", nationaliteField));

        // Niveau académique
        JPanel bacPanel = new JPanel();
        bacPanel.add(new JLabel("Niveau"));
        bacPanel.add(niveauBox);
        inputPanel.add(bacPanel);

        inputPanel.add(creerChamp("Formation", formationField));
        inputPanel.add(creerChamp("Chambre", chambreField));

        add(inputPanel, BorderLayout.WEST);
        JPanel btnPanel = new JPanel();
        btnPanel.add(btnModifie);
        add(btnPanel, BorderLayout.CENTER);
    }

    /**
     * Ajoute un champ de saisie avec un label.
     *
     * @param label Le label du champ
     * @param field Le champ de saisie associé
     * @return Un panneau contenant le label et le champ
     */
    private JPanel creerChamp(String label, JTextField field) {
        JPanel panel = new JPanel();
        panel.add(new JLabel(label));
        panel.add(field);
        return panel;
    }

    /**
     * Ajoute l'action du bouton de modification.
     */
    private void ajouterActionBoutonModification() {
        btnModifie.addActionListener(e -> {
            modifierInformationsEtudiant();
            JOptionPane.showMessageDialog(this, "Informations de l'étudiant mises à jour !");
            addWindow.dispose();
        });
    }

    /**
     * Modifie les informations de l'étudiant selon les valeurs saisies dans le formulaire.
     */
    private void modifierInformationsEtudiant() {
        _etudiant.setNom(nomField.getText());
        _etudiant.setPrenom(prenomField.getText());
        _etudiant.setJourNaissance(Integer.parseInt(jourField.getText()));
        _etudiant.setMoisNaissance((int) moisBox.getSelectedItem());
        _etudiant.setAnneeNaissance(Integer.parseInt(anneeField.getText()));
        _etudiant.setNationalite(nationaliteField.getText());
        _etudiant.setNiveau((String) niveauBox.getSelectedItem());
        _etudiant.setFormation(formationField.getText());
        _etudiant.setChambre(chambreField.getText());

        _vue.redraw();
    }
}
