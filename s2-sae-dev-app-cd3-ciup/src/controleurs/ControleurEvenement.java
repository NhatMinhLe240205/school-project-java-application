package controleurs;

import vues.VueEvenement;
import modeles.Evenement;
import modeles.Maison;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

/**
 * Contrôleur qui gère les actions sur la vue d'événements.
 * <p>
 * Ce contrôleur s'occupe d'ajouter, supprimer, modifier, consulter et rechercher
 * des événements. Il réagit aux clics sur les différents boutons de la vue.
 * </p>
 * 
 * @author DIALLO OUMAR
 */
public class ControleurEvenement implements ActionListener {

    // ------------------------------------
    // ATTRIBUTS
    // ------------------------------------
    private List<Evenement> evenements;
    private VueEvenement vue;

    // ------------------------------------
    // CONSTRUCTEUR
    // ------------------------------------
    /**
     * Constructeur qui lie la liste d'événements à la vue.
     *
     * @param evenements la liste d'événements gérée par l'application
     * @param vue        la vue affichant les événements et les boutons d'action
     */
    public ControleurEvenement(List<Evenement> evenements, VueEvenement vue) {
        this.evenements = evenements;
        this.vue = vue;

        // On attache cet écouteur à tous les boutons de la vue
        vue.getBtnAjouter().addActionListener(this);
        vue.getBtnSupprimer().addActionListener(this);
        vue.getBtnModifier().addActionListener(this);
        vue.getBtnVoirDescription().addActionListener(this);
        vue.getBtnRechercher().addActionListener(this);
        vue.getBtnReserver().addActionListener(this);
        vue.getBtnParticiper().addActionListener(this);

        // Mise à jour de la table au lancement
        majTable();
    }

    // ------------------------------------
    // METHODES
    // ------------------------------------
    /**
     * Met à jour le contenu de la table en vidant d'abord les lignes existantes
     * puis en ajoutant toutes les entrées de la liste d'événements.
     */
    private void majTable() {
        var model = vue.getTableModel();
        model.setRowCount(0); // Efface toutes les lignes
        for (Evenement e : evenements) {
            model.addRow(new Object[] { e.getNom(), e.getJour(), e.getMois(), e.getAnnee(), e.getMaison().getNom() });
        }
    }

    /**
     * Réagit à l'action de l'utilisateur sur la vue.
     * <p>
     * Selon le bouton cliqué, l'action correspondante est exécutée : ajouter un
     * événement, supprimer, modifier une description ou rechercher un événement.
     * </p>
     *
     * @param e l'événement déclenché par l'interface utilisateur
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        // Ajout d'un événement
        if (src == vue.getBtnAjouter()) {
            String nom = JOptionPane.showInputDialog("Nom de l'événement :");
            if (nom != null && !nom.isBlank()) {
                int jour = Integer.parseInt(JOptionPane.showInputDialog("Jour :"));
                int mois = Integer.parseInt(JOptionPane.showInputDialog("Mois :"));
                int annee = Integer.parseInt(JOptionPane.showInputDialog("Année :"));
                Maison maison = evenements.get(0).getMaison();
                Evenement newEvent = new Evenement(maison, nom, jour, mois, annee);
                evenements.add(newEvent);
                majTable();
            }
        }

        // Suppression d'un événement
        if (src == vue.getBtnSupprimer()) {
            int row = vue.getTableEvenements().getSelectedRow();
            if (row >= 0) {
                evenements.remove(row);
                majTable();
                vue.getDescriptionArea().setText("");
            }
        }

        // Modification de la description d'un événement
        if (src == vue.getBtnModifier()) {
            int row = vue.getTableEvenements().getSelectedRow();
            if (row >= 0) {
                Evenement event = evenements.get(row);
                String desc = JOptionPane.showInputDialog("Nouvelle description :", event.getDescription());
                if (desc != null) {
                    event.setDescription(desc);
                }
            }
        }

        // Affichage de la description de l'événement sélectionné
        if (src == vue.getBtnVoirDescription()) {
            int row = vue.getTableEvenements().getSelectedRow();
            if (row >= 0) {
                vue.getDescriptionArea().setText(evenements.get(row).toString());
            }
        }

        // Recherche d'un événement par nom
        if (src == vue.getBtnRechercher()) {
            String recherche = JOptionPane.showInputDialog("Nom de l'événement à rechercher :");
            if (recherche != null) {
                for (int i = 0; i < evenements.size(); i++) {
                    if (evenements.get(i).getNom().equalsIgnoreCase(recherche)) {
                        vue.getTableEvenements().setRowSelectionInterval(i, i);
                        vue.getDescriptionArea().setText(evenements.get(i).toString());
                        return;
                    }
                }
                JOptionPane.showMessageDialog(null, "Événement non trouvé.");
            }
        }

        // Confirmation de la réservation d'un événement
        if (src == vue.getBtnReserver()) {
            JOptionPane.showMessageDialog(null, "Réservation effectuée avec succès !");
        }

        // Confirmation de la participation à un événement
        if (src == vue.getBtnParticiper()) {
            JOptionPane.showMessageDialog(null, "Vous participez désormais à l'événement !");
        }
    }
}
