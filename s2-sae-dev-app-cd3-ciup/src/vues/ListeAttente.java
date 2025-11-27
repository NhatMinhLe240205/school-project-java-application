package vues;

import modeles.*;
import controleurs.ActionSuppressionEtudiant;
import ciup.ApplicationCIUP;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.time.LocalDateTime;
import java.util.ArrayList;

/**
 * Panel affichant la liste d'attente des étudiants.
 * <p>
 * Ce panneau permet d'afficher et gérer les étudiants en attente d'inscription
 * dans une maison résidentielle.
 * </p>
 * 
 * @author LI SONG
 */
public class ListeAttente extends JPanel {

    // ------------------------------------
    // ATTRIBUTS
    // ------------------------------------
    private JList listeEtudiants;
    private JLabel labelTitre;
    private ArrayList<EtudiantAttente> listeAttente;
    private JScrollPane scrollPane;

    // ------------------------------------
    // CONSTRUCTEUR
    // ------------------------------------
    /**
     * Constructeur initialisant la liste d'attente.
     */
    public ListeAttente() {
        super();
        initialiserInterface();
        if (!chargerListeAttente()) {
            pasUneMaisonResidentielle();
        }
    }

    // ------------------------------------
    // METHODES
    // ------------------------------------
    /**
     * Affiche un message si la maison sélectionnée n'est pas résidentielle.
     */
    private void pasUneMaisonResidentielle() {
        remove(scrollPane);
        add(new JLabel("Ce n'est pas une maison résidentielle"), BorderLayout.CENTER);
    }

    /**
     * Initialise l'interface graphique.
     */
    private void initialiserInterface() {
        setLayout(new BorderLayout());
        setBackground(new Color(250, 250, 250));
        labelTitre = new JLabel("Liste d'attente");
        add(labelTitre, BorderLayout.NORTH);

        JPanel conteneurListe = new JPanel();
        conteneurListe.setLayout(new BoxLayout(conteneurListe, BoxLayout.Y_AXIS));

        scrollPane = new JScrollPane(conteneurListe);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        add(scrollPane, BorderLayout.CENTER);
    }

    /**
     * Charge et affiche la liste d'attente.
     *
     * @return true si la liste a été chargée, false si la maison n'est pas résidentielle
     */
    private boolean chargerListeAttente() {
        Maison maison = ApplicationCIUP.getInstance().getMaison();
        if (maison instanceof MaisonResidentielle) {
            listeAttente = ((MaisonResidentielle) maison).getListeDAttente().getListAttentes();
        } else {
            return false;
        }

        // Mise à jour de l'affichage
        JViewport viewport = scrollPane.getViewport();
        JPanel conteneurListe = (JPanel) viewport.getView();
        conteneurListe.removeAll();

        listeAttente.forEach(etudiant -> conteneurListe.add(new PanelEtudiant(etudiant)));

        revalidate();
        repaint();
        return true;
    }

    // ------------------------------------
    // CLASSES INTERNES
    // ------------------------------------
    /**
     * Panel représentant un étudiant dans la liste d'attente.
     */
    private class PanelEtudiant extends JPanel {
        private JLabel labelNom;
        private JLabel labelPrenom;
        private JLabel labelAge;
        private JLabel labelNationalite;
        private JLabel labelNiveauBac;
        private JButton boutonMenu;
        private JPopupMenu menuContextuel;
        private EtudiantAttente etudiant;

        /**
         * Crée un panel pour un étudiant.
         *
         * @param etudiant L'étudiant à afficher
         */
        public PanelEtudiant(EtudiantAttente etudiant) {
            this.etudiant = etudiant;
            initialiserPanel();
            creerMenuContextuel();
        }

        /**
         * Initialise l'interface du panel étudiant.
         */
        private void initialiserPanel() {
            setLayout(new BorderLayout());
            setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

            JPanel panelCentre = new JPanel(new GridBagLayout());
            panelCentre.setOpaque(false);

            GridBagConstraints gbc = new GridBagConstraints();
            gbc.insets = new Insets(0, 5, 0, 5);

            // Initialisation des labels
            labelNom = new JLabel(etudiant.getNom());
            labelPrenom = new JLabel(etudiant.getPrenom());
            labelAge = new JLabel(String.valueOf(calculerAge()));
            labelNationalite = new JLabel(etudiant.getNationalite());
            labelNiveauBac = new JLabel(String.valueOf(etudiant.getEtudiant().getNiveau()));

            // Positionnement des composants
            gbc.gridx = 0;
            gbc.anchor = GridBagConstraints.WEST;
            panelCentre.add(labelNom, gbc);

            gbc.anchor = GridBagConstraints.CENTER;
            gbc.gridx++;
            panelCentre.add(labelPrenom, gbc);
            gbc.gridx++;
            panelCentre.add(labelAge, gbc);
            gbc.gridx++;
            panelCentre.add(labelNationalite, gbc);
            gbc.gridx++;
            panelCentre.add(labelNiveauBac, gbc);

            // Bouton menu contextuel
            boutonMenu = new JButton("⋮");
            boutonMenu.setMargin(new Insets(0, 10, 0, 10));

            add(panelCentre, BorderLayout.CENTER);
            add(boutonMenu, BorderLayout.EAST);
        }

        /**
         * Crée le menu contextuel pour l'étudiant.
         */
        private void creerMenuContextuel() {
            menuContextuel = new JPopupMenu();

            JMenuItem itemDetails = new JMenuItem("Plus d'informations");
            JMenuItem itemSupprimer = new JMenuItem("Supprimer de la liste");

            menuContextuel.add(itemDetails);
            menuContextuel.add(itemSupprimer);

            boutonMenu.addActionListener(e -> menuContextuel.show(boutonMenu, 0, boutonMenu.getHeight()));

            itemSupprimer.addActionListener(new ActionSuppressionEtudiant(listeAttente, etudiant));
        }

        /**
         * Calcule l'âge de l'étudiant.
         * 
         * @return l'âge calculé
         */
        private int calculerAge() {
            LocalDateTime maintenant = LocalDateTime.now();
            int age = maintenant.getYear() - etudiant.getEtudiant().getAnneeNaissance();

            if (etudiant.getEtudiant().getMoisNaissance() < maintenant.getMonthValue()
                    || (etudiant.getEtudiant().getMoisNaissance() == maintenant.getMonthValue()
                            && etudiant.getEtudiant().getJourNaissance() < maintenant.getDayOfMonth())) {
                age--;
            }

            return age;
        }
    }
}
