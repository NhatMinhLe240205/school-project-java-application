package vues;

import modeles.MaisonResidentielle;
import modeles.Etudiant;
import javax.swing.*;
import javax.swing.text.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Fenêtre permettant d'ajouter un nouvel étudiant.
 * <p>
 * Cette classe affiche un formulaire où l'utilisateur peut renseigner 
 * les informations d'un étudiant à ajouter dans une maison résidentielle.
 * </p>
 * 
 * @author LE NHAT MINH
 */
public class FenetreAjouteEtudiant extends JPanel {
    JFrame addWindow;
    MaisonResidentielle _maison;
    VueLayoutEtudiant _vue;

    private JTextField nomField;
    private JTextField prenomField;
    private JTextField jourField;
    private JComboBox<Integer> moisBox;
    private JTextField anneeField;
    private JTextField nationaliteField;
    private JComboBox<String> niveauBox;
    private JTextField formationField;
    private JTextField chambreField;

    JButton btnAjout;

    /**
     * Crée un champ de saisie avec un label.
     *
     * @param name Le label du champ
     * @return Un panneau contenant le label et le champ de saisie
     */
    public JPanel addTxtField(String name) {
        JPanel inputField = new JPanel();
        inputField.add(new JLabel(name));
        inputField.add(new JTextField(20));
        return inputField;
    }

    /**
     * Constructeur de la fenêtre d'ajout d'étudiant.
     *
     * @param maison La maison résidentielle où ajouter l'étudiant
     * @param vue    La vue globale des étudiants
     */
    public FenetreAjouteEtudiant(MaisonResidentielle maison, VueLayoutEtudiant vue) {

        addWindow = new JFrame("New Student");
        addWindow.setSize(400, 600);
        addWindow.setResizable(false);
        addWindow.setLocationRelativeTo(null);

        setLayout(new BorderLayout());
        _maison = maison;
        _vue = vue;

        nomField = new JTextField(20);
        prenomField = new JTextField(20);
        jourField = new JTextField(2);
        moisBox = new JComboBox<>(new Integer[] { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12 });
        anneeField = new JTextField(4);
        nationaliteField = new JTextField(20);
        niveauBox = new JComboBox<>(
                new String[] { "Bac+1", "Bac+2", "Bac+3", "Bac+4", "Bac+5", "Bac+6", "Bac+7", "Bac+8" });
        formationField = new JTextField(20);
        chambreField = new JTextField(20);

        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new BoxLayout(inputPanel, BoxLayout.PAGE_AXIS));

        // Ajout des champs au formulaire
        inputPanel.add(addTxtField("Nom"));
        inputPanel.add(addTxtField("Prenom"));

        // ---Date de naissance---
        inputPanel.add(new JLabel("Date de naissance : "));
        JPanel datePanel = new JPanel();
        datePanel.add(new JLabel("Jour"));
        datePanel.add(jourField);
        datePanel.add(new JLabel("Mois"));
        datePanel.add(moisBox);
        datePanel.add(new JLabel("Annee"));
        datePanel.add(anneeField);
        inputPanel.add(datePanel);

        // ---Nationalité---
        inputPanel.add(addTxtField("Nationalite"));

        // ---Niveau---
        JPanel bacPanel = new JPanel();
        bacPanel.add(new JLabel("Niveau"));
        bacPanel.add(niveauBox);
        inputPanel.add(bacPanel);

        // ---Formation---
        inputPanel.add(addTxtField("Formation"));

        // ---Chambre---
        inputPanel.add(addTxtField("Chambre"));

        btnAjout = new JButton("Ajout");
        add(inputPanel, BorderLayout.WEST);

        JPanel btnPanel = new JPanel();
        btnPanel.add(btnAjout);
        add(btnPanel, BorderLayout.CENTER);

        addWindow.add(this);
        addWindow.setVisible(true);

        // Gestion de l'événement du bouton d'ajout
        btnAjout.addActionListener(e -> {
            String nom = nomField.getText();
            String prenom = prenomField.getText();
            int jour = Integer.parseInt(jourField.getText());
            int mois = (int) moisBox.getSelectedItem();
            int annee = Integer.parseInt(anneeField.getText());
            String nationalite = nationaliteField.getText();
            String niveau = (String) niveauBox.getSelectedItem();
            String formation = formationField.getText();
            String chambre = chambreField.getText();

            // Création d'un nouvel étudiant avec un identifiant unique
            Etudiant etudiantCreer = new Etudiant();
            int num = 0;
            for (int i = 0; i < _maison.getSize(); i++) {
                if (_maison.getEtudiant(i).getId() > num) {
                    num = _maison.getEtudiant(i).getId();
                }
            }
            etudiantCreer.setId(num + 1);
            etudiantCreer.setNom(nom);
            etudiantCreer.setPrenom(prenom);
            etudiantCreer.setJourNaissance(jour);
            etudiantCreer.setMoisNaissance(mois);
            etudiantCreer.setAnneeNaissance(annee);
            etudiantCreer.setNationalite(nationalite);
            etudiantCreer.setNiveau(niveau);
            etudiantCreer.setFormation(formation);
            etudiantCreer.setChambre(chambre);

            // Ajout de l'étudiant à la maison et mise à jour de la vue
            _maison.ajouterEtudiant(etudiantCreer);
            _vue.redraw();
            JOptionPane.showMessageDialog(this, "Student info updated!");
            addWindow.dispose(); // Fermeture de la fenêtre après mise à jour
        });
    }
}
