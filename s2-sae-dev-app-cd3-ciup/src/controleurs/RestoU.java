package controleurs;

import modeles.RestosU;
import modeles.Menu;
import modeles.Plat;
import vues.VueRestoU;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

/**
 * Contrôleur gérant les actions du module RestoU.
 * 
 * <p>
 * Ce contrôleur traite les ajouts et suppressions de plats et de menus,
 * ainsi que la commande d'un menu. Il est lié à la vue {@link VueRestoU}
 * et au modèle {@link RestosU}.
 * </p>
 * 
 * @author DIALLO OUMAR
 */
public class RestoU implements ActionListener {
	
    // ------------------------------------
    // ATTRIBUTS
    // ------------------------------------
    private RestosU _modele;
    private VueRestoU _vue;

    public static final String ACTION_AJOUT_PLAT = "AJOUT_PLAT";
    public static final String ACTION_SUPPR_PLAT = "SUPPR_PLAT";
    public static final String ACTION_COMMANDER_MENU = "COMMANDER_MENU";
    public static final String ACTION_AJOUT_MENU = "AJOUT_MENU";
    public static final String ACTION_SUPPR_MENU = "SUPPR_MENU";

    /**
     * Constructeur qui attache les écouteurs aux boutons de la vue RestoU.
     * 
     * @param modele le modèle contenant les menus et plats
     * @param vue la vue associée au module RestoU
     */
    
    // ------------------------------------
    // CONSTRUCTEUR
    // ------------------------------------
    public RestoU(RestosU modele, VueRestoU vue) {
        _modele = modele;
        _vue = vue;

        // Attachement des écouteurs aux boutons en utilisant les actionCommand définies
        _vue.getAjoutPlatButton().setActionCommand(ACTION_AJOUT_PLAT);
        _vue.getSupprPlatButton().setActionCommand(ACTION_SUPPR_PLAT);
        _vue.getCommanderMenuButton().setActionCommand(ACTION_COMMANDER_MENU);
        _vue.getAjoutMenuButton().setActionCommand(ACTION_AJOUT_MENU);
        _vue.getSupprMenuButton().setActionCommand(ACTION_SUPPR_MENU);
        
        _vue.getAjoutPlatButton().addActionListener(this);
        _vue.getSupprPlatButton().addActionListener(this);
        _vue.getCommanderMenuButton().addActionListener(this);
        _vue.getAjoutMenuButton().addActionListener(this);
        _vue.getSupprMenuButton().addActionListener(this);
    }

    /**
     * Ouvre un dialogue modal pour ajouter un nouveau menu.
     * <p>
     * Le dialogue récupère les informations (jour, mois, année, type), vérifie qu'un menu
     * n'existe pas déjà pour la même date, et ajoute le nouveau menu au modèle.
     * </p>
     */
    
    // ------------------------------------
    // METHODES
    // ------------------------------------
    private void ajouterMenu() {
        // Utilisation d'un parent générique pour éviter la ClassCastException.
        Window parent = SwingUtilities.getWindowAncestor(_vue);
        JDialog dialog;
        if (parent instanceof JFrame) {
            dialog = new JDialog((JFrame) parent, "Ajouter un Menu", true);
        } else if (parent instanceof JDialog) {
            dialog = new JDialog((JDialog) parent, "Ajouter un Menu", true);
        } else {
            dialog = new JDialog((Frame) null, "Ajouter un Menu", true);
        }
        
        dialog.setLayout(new GridLayout(5, 2));

        // Création des champs du formulaire
        JTextField jourField = new JTextField();
        JTextField moisField = new JTextField();
        JTextField anneeField = new JTextField();
        JTextField typeField = new JTextField();

        dialog.add(new JLabel("Jour :"));
        dialog.add(jourField);
        dialog.add(new JLabel("Mois :"));
        dialog.add(moisField);
        dialog.add(new JLabel("Année :"));
        dialog.add(anneeField);
        dialog.add(new JLabel("Type (ex: Déjeuner) :"));
        dialog.add(typeField);

        JButton valider = new JButton("Valider");
        dialog.add(new JLabel());  // espace vide
        dialog.add(valider);

        // Action du bouton de validation
        valider.addActionListener(e -> {
            try {
                int jour = Integer.parseInt(jourField.getText().trim());
                int mois = Integer.parseInt(moisField.getText().trim());
                int annee = Integer.parseInt(anneeField.getText().trim());
                String type = typeField.getText().trim();

                // Vérification des doublons
                for (Menu m : _modele.getMenus()) {
                    if (m.getJour() == jour && m.getMois() == mois && m.getAnnee() == annee) {
                        JOptionPane.showMessageDialog(dialog, "Un menu existe déjà pour cette date.", "Doublon", JOptionPane.WARNING_MESSAGE);
                        return;
                    }
                }

                // Crée et ajoute le nouveau menu
                Menu menu = new Menu(jour, mois, annee);
                menu.setType(type);
                _modele.ajouterMenu(menu);

                _vue.redessiner();
                dialog.dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Erreur : données invalides.", "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        });

        dialog.pack();
        dialog.setLocationRelativeTo(parent);
        dialog.setVisible(true);
    }

    /**
     * Ouvre un dialogue modal pour ajouter un nouveau plat à un menu sélectionné.
     * <p>
     * Le dialogue récupère le nom et le prix du plat, puis l'ajoute au menu.
     * </p>
     */
    private void ajouterPlat() {
        int selectedRow = _vue.getMenuTable().getSelectedRow();
        if (selectedRow < 0 || selectedRow >= _modele.getMenus().size()) {
            JOptionPane.showMessageDialog(_vue, "Veuillez sélectionner un menu.", "Erreur", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Menu menu = _modele.getMenus().get(selectedRow);

        Window parent = SwingUtilities.getWindowAncestor(_vue);
        JDialog dialog;
        if (parent instanceof JFrame) {
            dialog = new JDialog((JFrame) parent, "Ajouter un Plat", true);
        } else if (parent instanceof JDialog) {
            dialog = new JDialog((JDialog) parent, "Ajouter un Plat", true);
        } else {
            dialog = new JDialog((Frame) null, "Ajouter un Plat", true);
        }
        
        dialog.setLayout(new GridLayout(3, 2));

        JTextField nomField = new JTextField();
        JTextField prixField = new JTextField();

        dialog.add(new JLabel("Nom du plat :"));
        dialog.add(nomField);
        dialog.add(new JLabel("Prix (€) :"));
        dialog.add(prixField);
        dialog.add(new JLabel());
        JButton valider = new JButton("Valider");
        dialog.add(valider);

        valider.addActionListener(ev -> {
            try {
                String nom = nomField.getText().trim();
                int prix = Integer.parseInt(prixField.getText().trim());
                Plat plat = new Plat(menu, nom, prix);
                menu.addPlat(plat);
                _vue.redessiner();
                _vue.getMenuTable().setRowSelectionInterval(selectedRow, selectedRow);
                _vue.mettreAJourListePlatsPourMenu(selectedRow);
                dialog.dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Erreur : données invalides.", "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        });

        dialog.pack();
        dialog.setLocationRelativeTo(parent);
        dialog.setVisible(true);
    }

    /**
     * Supprime le plat sélectionné dans un menu.
     * <p>
     * Si aucun menu ou plat n'est sélectionné, un message d'erreur est affiché.
     * </p>
     */
    private void supprimerPlat() {
        int selectedMenu = _vue.getMenuTable().getSelectedRow();
        int selectedPlat = _vue.getPlatsList().getSelectedIndex();

        if (selectedMenu < 0 || selectedMenu >= _modele.getMenus().size()) {
            JOptionPane.showMessageDialog(_vue, "Veuillez sélectionner un menu.", "Erreur", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (selectedPlat < 0) {
            JOptionPane.showMessageDialog(_vue, "Veuillez sélectionner un plat à supprimer.", "Erreur", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Menu menu = _modele.getMenus().get(selectedMenu);
        if (selectedPlat < menu.getPlats().size()) {
            menu.getPlats().remove(selectedPlat);
            _vue.redessiner();
            _vue.getMenuTable().setRowSelectionInterval(selectedMenu, selectedMenu);
        }
    }

    /**
     * Affiche la confirmation de commande d'un menu.
     * <p>
     * Si le menu est vide, une information est affichée. Sinon, le détail et le total de la commande sont présentés.
     * </p>
     */
    private void commanderMenu() {
        int selectedMenu = _vue.getMenuTable().getSelectedRow();

        if (selectedMenu < 0 || selectedMenu >= _modele.getMenus().size()) {
            JOptionPane.showMessageDialog(_vue, "Veuillez sélectionner un menu.", "Erreur", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Menu menu = _modele.getMenus().get(selectedMenu);
        List<Plat> plats = menu.getPlats();

        if (plats.isEmpty()) {
            JOptionPane.showMessageDialog(_vue, "Ce menu ne contient aucun plat.", "Information", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        int total = 0;
        StringBuilder details = new StringBuilder();
        for (Plat plat : plats) {
            details.append("- ").append(plat.getNom()).append(" : ").append(plat.getPrix()).append("€\n");
            total += plat.getPrix();
        }

        JOptionPane.showMessageDialog(_vue,
                "Commande du menu \"" + menu.getType() + "\" du " + menu.getJour() + "/" + menu.getMois() + "/" + menu.getAnnee() + " :\n\n"
                        + details + "\nTotal à payer : " + total + " €",
                "Confirmation de commande",
                JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Supprime le menu sélectionné après confirmation.
     * <p>
     * Si aucun menu n'est sélectionné, un avertissement s'affiche.
     * </p>
     */
    private void supprimerMenu() {
        int selectedRow = _vue.getMenuTable().getSelectedRow();
        if (selectedRow < 0 || selectedRow >= _modele.getMenus().size()) {
            JOptionPane.showMessageDialog(_vue, "Veuillez sélectionner un menu à supprimer.", "Erreur", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(_vue, "Supprimer ce menu ?", "Confirmation", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            _modele.getMenus().remove(selectedRow);
            _vue.redessiner();
        }
    }

    /**
     * Traite les événements d'action déclenchés par les boutons de la vue RestoU.
     * 
     * <p>
     * Selon l'action command, cet écouteur appelle la méthode correspondante
     * pour ajouter/supprimer un plat ou un menu, ou commander un menu.
     * </p>
     *
     * @param e L'événement généré par l'interaction utilisateur.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        if (ACTION_AJOUT_PLAT.equals(command)) {
            ajouterPlat();
        } else if (ACTION_SUPPR_PLAT.equals(command)) {
            supprimerPlat();
        } else if (ACTION_COMMANDER_MENU.equals(command)) {
            commanderMenu();
        } else if (ACTION_AJOUT_MENU.equals(command)) {
            ajouterMenu();
        } else if (ACTION_SUPPR_MENU.equals(command)) {
            supprimerMenu();
        }
    }
}
