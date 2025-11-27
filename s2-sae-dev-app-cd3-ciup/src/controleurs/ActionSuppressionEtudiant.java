package controleurs;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import ciup.ApplicationCIUP;
import modeles.EtudiantAttente;
import vues.ListeAttente;

/**
 * Gère l'action de suppression d'un étudiant de la liste d'attente.
 * <p>
 * Lorsqu'un événement est déclenché, cet écouteur retire l'étudiant spécifié
 * de la liste et rafraîchit l'affichage en chargeant une nouvelle vue ListeAttente.
 * </p>
 * 
 * @author LE NHAT MINH
 */
public class ActionSuppressionEtudiant implements ActionListener {

    // ------------------------------------
    // ATTRIBUTS
    // ------------------------------------
    private ArrayList<EtudiantAttente> list;
    private EtudiantAttente etudiant;

    // ------------------------------------
    // CONSTRUCTEUR
    // ------------------------------------
    /**
     * Crée un nouvel écouteur pour la suppression d'un étudiant.
     *
     * @param list      la liste d'attente contenant les étudiants
     * @param etudiant  l'étudiant à supprimer
     */
    public ActionSuppressionEtudiant(ArrayList<EtudiantAttente> list, EtudiantAttente etudiant) {
        this.list = list;
        this.etudiant = etudiant;
    }

    // ------------------------------------
    // METHODES
    // ------------------------------------
    /**
     * Supprime l'étudiant de la liste et met à jour l'affichage.
     *
     * @param e l'événement déclenché
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        list.remove(etudiant);
        ApplicationCIUP.getInstance().setContenu(new ListeAttente());
    }
}
