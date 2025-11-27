package modeles;

import java.io.Serializable;

/**
 * Classe Etudiant représentant un étudiant.
 * 
 * <p>
 * Cette classe étend la classe Personne et implémente Serializable. Elle stocke
 * des informations relatives à un étudiant, telles que la maison résidentielle,
 * la nationalité, la chambre, le niveau d'études et la formation.
 * </p>
 */
public class Etudiant extends Personne implements Serializable {

    // ------------------------------------
    // ATTRIBUTS
    // ------------------------------------
    private static final long serialVersionUID = 1L;
    private MaisonResidentielle maison;
    private String nationalite;
    private String chambre;
    private String niveau;
    private String formation;

    // ------------------------------------
    // CONSTRUCTEUR
    // ------------------------------------
    /**
     * Constructeur complet de la classe Etudiant.
     *
     * @param id              l'identifiant de l'étudiant
     * @param nom             le nom de l'étudiant
     * @param prenom          le prénom de l'étudiant
     * @param anneeNaissance  l'année de naissance de l'étudiant
     * @param moisNaissance   le mois de naissance de l'étudiant
     * @param jourNaissance   le jour de naissance de l'étudiant
     * @param maison          la maison résidentielle à laquelle l'étudiant appartient
     * @param nationalite     la nationalité de l'étudiant
     * @param chambre         la chambre de l'étudiant
     * @param niveau          le niveau d'études de l'étudiant
     * @param formation       la formation de l'étudiant
     */
    public Etudiant(int id, String nom, String prenom, int anneeNaissance, int moisNaissance, int jourNaissance,
            MaisonResidentielle maison, String nationalite, String chambre, String niveau, String formation) {
        super(id, nom, prenom, anneeNaissance, moisNaissance, jourNaissance);
        this.maison = maison;
        this.chambre = chambre;
        this.niveau = niveau;
        this.formation = formation;
    }

    /**
     * Constructeur par défaut.
     */
    public Etudiant() {
    }

    // ------------------------------------
    // GETTERS
    // ------------------------------------
    /**
     * Retourne la maison résidentielle de l'étudiant.
     *
     * @return la maison résidentielle
     */
    public MaisonResidentielle getMaison() {
        return this.maison;
    }

    /**
     * Retourne la nationalité de l'étudiant.
     *
     * @return la nationalité
     */
    public String getNationalite() {
        return this.nationalite;
    }

    /**
     * Retourne la chambre de l'étudiant.
     *
     * @return la chambre
     */
    public String getChambre() {
        return this.chambre;
    }

    /**
     * Retourne le niveau d'études de l'étudiant.
     *
     * @return le niveau d'études
     */
    public String getNiveau() {
        return this.niveau;
    }

    /**
     * Retourne la formation de l'étudiant.
     *
     * @return la formation
     */
    public String getFormation() {
        return this.formation;
    }

    // ------------------------------------
    // SETTERS
    // ------------------------------------
    /**
     * Définit la formation de l'étudiant.
     *
     * @param formation la formation à assigner
     */
    public void setFormation(String formation) {
        this.formation = formation;
    }

    /**
     * Définit la maison résidentielle de l'étudiant.
     *
     * @param maison la nouvelle maison résidentielle
     */
    public void setMaison(MaisonResidentielle maison) {
        this.maison = maison;
    }

    /**
     * Définit la nationalité de l'étudiant.
     *
     * @param nationalite la nationalité à assigner
     */
    public void setNationalite(String nationalite) {
        this.nationalite = nationalite;
    }

    /**
     * Définit la chambre de l'étudiant.
     *
     * @param chambre la chambre à assigner
     */
    public void setChambre(String chambre) {
        this.chambre = chambre;
    }

    /**
     * Définit le niveau d'études de l'étudiant.
     *
     * @param niveau le niveau d'études à assigner
     */
    public void setNiveau(String niveau) {
        this.niveau = niveau;
    }

    // ------------------------------------
    // METHODES
    // ------------------------------------
    /**
     * Retourne une représentation textuelle de l'étudiant.
     *
     * @return une chaîne décrivant l'étudiant
     */
    public String toString() {
        return "Etudiant en " + this.niveau + ", " + this.nom + " " + this.prenom + "." + " Né le "
                + this.anneeNaissance + "-" + this.moisNaissance + "-" + this.jourNaissance + ". Réside dans la "
                + maison.getNom() + " Chambre " + this.chambre + ". " + "De nationalité " + this.nationalite + ".\n";
    }
}
