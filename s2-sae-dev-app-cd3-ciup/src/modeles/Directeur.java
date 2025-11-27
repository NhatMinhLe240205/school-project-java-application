package modeles;

import java.io.Serializable;

/**
 * Classe Directeur étendant Personne et implémentant Serializable.
 * 
 * Représente le directeur d'une maison résidentielle.
 */
public class Directeur extends Personne implements Serializable {

    // ------------------------------------
    // ATTRIBUTS
    // ------------------------------------
    private static final long serialVersionUID = 1L;
    private Maison maison;

    // ------------------------------------
    // CONSTRUCTEUR
    // ------------------------------------
    /**
     * Constructeur complet de la classe Directeur.
     * 
     * @param id             l'identifiant du directeur
     * @param nom            le nom du directeur
     * @param prenom         le prénom du directeur
     * @param anneeNaissance l'année de naissance du directeur
     * @param moisNaissance  le mois de naissance du directeur
     * @param jourNaissance  le jour de naissance du directeur
     * @param maison         la maison résidentielle associée
     */
    public Directeur(int id, String nom, String prenom, int anneeNaissance, int moisNaissance, int jourNaissance,
            MaisonResidentielle maison) {
        super(id, nom, prenom, anneeNaissance, moisNaissance, jourNaissance);
        this.maison = maison;
    }

    /**
     * Constructeur par défaut.
     */
    public Directeur() {
    }

    // ------------------------------------
    // METHODES
    // ------------------------------------
    /**
     * Renvoie une représentation textuelle du directeur.
     * 
     * @return une chaîne décrivant le directeur
     */
    public String toString() {
        return "Directeur " + this.nom + " " + this.prenom + "." + " Né le " + this.anneeNaissance + "-"
                + this.moisNaissance + "-" + this.jourNaissance + ". Directeur de la " + maison.getNom() + ".\n";
    }

    // ------------------------------------
    // GETTERS
    // ------------------------------------
    /**
     * Retourne la maison associée.
     * 
     * @return la maison
     */
    public Maison getMaison() {
        return this.maison;
    }

    // ------------------------------------
    // SETTERS
    // ------------------------------------
    /**
     * Définit la maison associée.
     * 
     * @param maison la nouvelle maison à associer
     */
    public void setMaison(Maison maison) {
        this.maison = maison;
    }

}
