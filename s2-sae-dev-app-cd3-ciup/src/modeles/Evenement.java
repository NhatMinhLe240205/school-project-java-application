package modeles;

import java.io.Serializable;

/**
 * La classe Evenement représente un événement associé à une maison.
 * <p>
 * Un événement contient un nom, une date (jour, mois, année) et une description.
 * </p>
 */
public class Evenement implements Serializable {
    // ------------------------------------
    // ATTRIBUTS
    // ------------------------------------
    private static final long serialVersionUID = 1L;
    private Maison maison;
    private String nom;
    private int jour;
    private int mois;
    private int annee;
    private String description;

    // ------------------------------------
    // CONSTRUCTEUR
    // ------------------------------------
    /**
     * Constructeur complet de la classe Evenement.
     *
     * @param maison la maison associée à l'événement
     * @param nom le nom de l'événement
     * @param jour le jour de l'événement
     * @param mois le mois de l'événement
     * @param annee l'année de l'événement
     */
    public Evenement(Maison maison, String nom, int jour, int mois, int annee) {
        this.maison = maison;
        this.nom = nom;
        this.jour = jour;
        this.mois = mois;
        this.annee = annee;
        this.description = "Non description";
    }

    /**
     * Constructeur par défaut de Evenement.
     */
    public Evenement() {
        this.description = "Non description";
    }

    // ------------------------------------
    // GETTERS
    // ------------------------------------
    /**
     * Retourne la maison associée à l'événement.
     *
     * @return la maison
     */
    public Maison getMaison() {
        return this.maison;
    }

    /**
     * Retourne le nom de l'événement.
     *
     * @return le nom
     */
    public String getNom() {
        return this.nom;
    }

    /**
     * Retourne le jour de l'événement.
     *
     * @return le jour
     */
    public int getJour() {
        return this.jour;
    }

    /**
     * Retourne le mois de l'événement.
     *
     * @return le mois
     */
    public int getMois() {
        return this.mois;
    }

    /**
     * Retourne l'année de l'événement.
     *
     * @return l'année
     */
    public int getAnnee() {
        return this.annee;
    }

    /**
     * Retourne la description de l'événement.
     *
     * @return la description
     */
    public String getDescription() {
        return description;
    }

    // ------------------------------------
    // SETTERS
    // ------------------------------------
    /**
     * Définir le jour de l'événement.
     * 
     * @param jour le jour à définir ; doit être entre 1 et 31
     */
    public void setJour(int jour) {
        if (jour < 1 || jour > 31) {
            throw new IllegalArgumentException("Jour invalide : " + jour);
        }
        this.jour = jour;
    }

    /**
     * Définir le mois de l'événement.
     * 
     * @param mois le mois à définir ; doit être entre 1 et 12
     */
    public void setMois(int mois) {
        if (mois < 1 || mois > 12) {
            throw new IllegalArgumentException("Mois invalide : " + mois);
        }
        this.mois = mois;
    }

    /**
     * Définir l'année de l'événement.
     * 
     * @param annee l'année à définir ; doit être supérieure à 0
     */
    public void setAnnee(int annee) {
        if (annee <= 0) {
            throw new IllegalArgumentException("Année invalide : " + annee);
        }
        this.annee = annee;
    }

    /**
     * Définit la maison associée à l'événement.
     * 
     * @param maison la maison à définir
     */
    public void setMaison(Maison maison) {
        this.maison = maison;
    }

    /**
     * Définit le nom de l'événement.
     * 
     * @param nom le nom à définir
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * Définit la description de l'événement.
     * 
     * @param description la description à définir
     */
    public void setDescription(String description) {
        this.description = description;
    }

    // ------------------------------------
    // METHODES
    // ------------------------------------
    /**
     * Renvoie une représentation textuelle de l'événement.
     *
     * @return une chaîne décrivant l'événement
     */
    public String toString() {
        return "Evenement " + this.nom + ". " + " A lieu le " + this.annee + "-" + this.mois + "-" + this.jour
                + " dans la " + maison.getNom() + ". Description :" + this.description + '\n';
    }

}
