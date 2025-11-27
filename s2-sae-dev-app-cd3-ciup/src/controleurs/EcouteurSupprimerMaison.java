package controleurs;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import vues.*;
import modeles.*;

/**
 * Écouteur pour la suppression d'une maison résidentielle.
 * <p>
 * Ce contrôleur gère la confirmation et la suppression d'une maison depuis le modèle,
 * ainsi que la mise à jour de l'affichage dans la vue (VueAccueil).
 * Lorsqu'un utilisateur confirme la suppression dans le dialogue de détail,
 * la maison est retirée du modèle et la carte associée à la maison est retirée de la grille.
 * </p>
 * 
 * @author EL MOKHTARI BILAL
 */
public class EcouteurSupprimerMaison implements ActionListener {

    // ------------------------------------
    // ATTRIBUTS
    // ------------------------------------
    private CIUP modele;
    private VueAccueil vue;
    private MaisonResidentielle maison;
    private JDialog detailDialog;

    // ------------------------------------
    // CONSTRUCTEUR
    // ------------------------------------
    /**
     * Crée un nouvel écouteur pour la suppression d'une maison.
     * 
     * @param modele       Le modèle CIUP contenant la liste des maisons.
     * @param vue          La vue d'accueil affichant les maisons.
     * @param maison       La maison résidentielle à supprimer.
     * @param detailDialog Le dialogue affichant les détails de la maison.
     */
    public EcouteurSupprimerMaison(CIUP modele, VueAccueil vue, MaisonResidentielle maison, JDialog detailDialog) {
        this.modele = modele;
        this.vue = vue;
        this.maison = maison;
        this.detailDialog = detailDialog;
    }

    // ------------------------------------
    // METHODES
    // ------------------------------------
    /**
     * Traite l'action de suppression déclenchée par l'utilisateur.
     * <p>
     * Affiche une boîte de confirmation et, si l'utilisateur confirme,
     * supprime la maison du modèle et retire les composants associés dans la grille de la vue.
     * En cas d'erreur, un message d'erreur est affiché.
     * </p>
     * 
     * @param e L'événement déclenché par l'interaction de l'utilisateur.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        int choix = JOptionPane.showConfirmDialog(detailDialog, "Voulez-vous vraiment supprimer cette maison ?",
                "Confirmation de suppression", JOptionPane.YES_NO_OPTION);

        if (choix == JOptionPane.YES_OPTION) {
            supprimerMaison();
        }
    }

    /**
     * Supprime la maison du modèle et met à jour l'affichage.
     */
    private void supprimerMaison() {
        try {
            int index = modele.getListeMaison().indexOf(maison);
            if (index == -1) {
                JOptionPane.showMessageDialog(detailDialog, "Maison introuvable dans le modèle.", "Erreur",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Suppression de la maison dans le modèle
            modele.supprimerMaison(maison);

            // Suppression des composants associés dans la vue
            mettreAJourAffichage(index);

            JOptionPane.showMessageDialog(detailDialog, "Maison supprimée.");
            detailDialog.dispose();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(detailDialog, "La suppression a échoué : " + ex.getMessage(), "Erreur",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Met à jour l'affichage de la vue après la suppression de la maison.
     * 
     * @param index L'index de la maison supprimée dans la liste
     */
    private void mettreAJourAffichage(int index) {
        JLayeredPane carteASupprimer = vue.getMaisonCard(index);
        vue.getGridMaisons().remove(carteASupprimer);
        vue.getMaisonCards().remove(index);
        vue.getBoutonsMaisons().remove(index);

        // Rafraîchissement de l'affichage
        vue.getGridMaisons().revalidate();
        vue.getGridMaisons().repaint();
    }
}
