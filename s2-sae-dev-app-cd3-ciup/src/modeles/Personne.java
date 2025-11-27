package modeles;

import java.io.Serializable;

/**
 * Classe abstraite représentant une personne.
 * <p>
 * Cette classe définit les attributs de base d'une personne, tels que l'identifiant,
 * le nom, le prénom et la date de naissance. Elle est destinée à être étendue par des
 * classes plus spécifiques comme {@code Etudiant} ou {@code Directeur}.
 * </p>
 */
public abstract class Personne implements Serializable {
    // ------------------------------------
    // ATTRIBUTS
    // ------------------------------------
    private static final long serialVersionUID = 1L;

    protected int id;
    protected String nom;
    protected String prenom;
    protected int anneeNaissance;
    protected int moisNaissance;
    protected int jourNaissance;

    // ------------------------------------
    // CONSTRUCTEUR
    // ------------------------------------
    /**
     * Constructeur de la classe Personne.
     *
     * @param id              l'identifiant de la personne
     * @param nom             le nom de la personne
     * @param prenom          le prénom de la personne
     * @param anneeNaissance  l'année de naissance
     * @param moisNaissance   le mois de naissance
     * @param jourNaissance   le jour de naissance
     * @throws IllegalArgumentException si une des valeurs est invalide
     */
    Personne(int id, String nom, String prenom, int anneeNaissance, int moisNaissance, int jourNaissance) {
        if (id < 0 || anneeNaissance < 0 || moisNaissance <= 0 || jourNaissance <= 0) {
            throw new IllegalArgumentException("L'id, anneeNaissance, moisNaissance, jourNaissance doit être positif.");
        }
        if (moisNaissance > 12) {
            throw new IllegalArgumentException("Le moisNaissance doit être compris entre 1 et 12.");
        }
        if (jourNaissance > 31) {
            throw new IllegalArgumentException("Le jourNaissance doit être compris entre 1 et 31.");
        }

        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.anneeNaissance = anneeNaissance;
        this.moisNaissance = moisNaissance;
        this.jourNaissance = jourNaissance;
    }

    /**
     * Constructeur par défaut.
     */
    public Personne() {
    }

    // ------------------------------------
    // GETTERS
    // ------------------------------------
    /**
     * Retourne le nom de la personne.
     *
     * @return le nom
     */
    public String getNom() {
        return this.nom;
    }

    /**
     * Retourne le prénom de la personne.
     *
     * @return le prénom
     */
    public String getPrenom() {
        return this.prenom;
    }

    /**
     * Retourne l'année de naissance.
     *
     * @return l'année de naissance
     */
    public int getAnneeNaissance() {
        return this.anneeNaissance;
    }

    /**
     * Retourne la date de naissance sous forme de chaîne formatée.
     *
     * @return la date de naissance sous format "YYYY-MM-DD"
     */
    public String getDateNaissance() {
        return this.anneeNaissance + "-" + this.moisNaissance + "-" + this.jourNaissance;
    }

    /**
     * Retourne l'identifiant de la personne.
     *
     * @return l'identifiant
     */
    public int getId() {
        return this.id;
    }

    /**
     * Retourne le mois de naissance.
     *
     * @return le mois de naissance
     */
    public int getMoisNaissance() {
        return this.moisNaissance;
    }

    /**
     * Retourne le jour de naissance.
     *
     * @return le jour de naissance
     */
    public int getJourNaissance() {
        return this.jourNaissance;
    }

    // ------------------------------------
    // SETTERS
    // ------------------------------------
    /**
     * Définit l'année de naissance.
     *
     * @param anneeNaissance la nouvelle année de naissance
     * @throws IllegalArgumentException si l'année est négative
     */
    public void setAnneeNaissance(int anneeNaissance) {
        if (anneeNaissance < 0) {
            throw new IllegalArgumentException("L'anneeNaissance doit être positif.");
        }
        this.anneeNaissance = anneeNaissance;
    }

    /**
     * Définit le mois de naissance.
     *
     * @param moisNaissance le nouveau mois de naissance
     * @throws IllegalArgumentException si le mois est invalide
     */
    public void setMoisNaissance(int moisNaissance) {
        if (moisNaissance <= 0) {
            throw new IllegalArgumentException("Le moisNaissance doit être positif.");
        }
        if (moisNaissance > 12) {
            throw new IllegalArgumentException("Le moisNaissance doit être compris entre 1 et 12.");
        }
        this.moisNaissance = moisNaissance;
    }

    /**
     * Définit le jour de naissance.
     *
     * @param jourNaissance le nouveau jour de naissance
     * @throws IllegalArgumentException si le jour est invalide
     */
    public void setJourNaissance(int jourNaissance) {
        if (jourNaissance <= 0) {
            throw new IllegalArgumentException("Le jourNaissance doit être positif.");
        }
        if (jourNaissance > 31) {
            throw new IllegalArgumentException("Le jourNaissance doit être compris entre 1 et 31.");
        }
        this.jourNaissance = jourNaissance;
    }

    /**
     * Définit le nom de la personne.
     *
     * @param nom le nouveau nom
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * Définit le prénom de la personne.
     *
     * @param prenom le nouveau prénom
     */
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    /**
     * Définit l'identifiant de la personne.
     *
     * @param id le nouvel identifiant
     * @throws IllegalArgumentException si l'identifiant est négatif
     */
    public void setId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("L'id doit être positif.");
        }
        this.id = id;
    }

    // ------------------------------------
    // METHODES
    // ------------------------------------
    /**
     * Méthode abstraite permettant d'obtenir une représentation textuelle de la personne.
     *
     * @return une chaîne décrivant la personne
     */
    public abstract String toString();
}
