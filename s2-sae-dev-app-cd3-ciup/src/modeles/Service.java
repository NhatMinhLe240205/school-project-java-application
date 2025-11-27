package modeles;

import java.io.Serializable;

/**
 * Classe représentant un service.
 * <p>
 * Un service est défini par un identifiant, un nom et une description.
 * Il peut être utilisé pour gérer différentes prestations offertes au sein d'une maison.
 * </p>
 */
public class Service implements Serializable {
    // ---------------------------
    // ATTRIBUTS
    // ---------------------------
    private static final long serialVersionUID = 1L;

    private int id;
    private String nom;
    private String description;

    // ---------------------------
    // CONSTRUCTEUR
    // ---------------------------
    /**
     * Constructeur permettant d'initialiser un service avec un identifiant et un nom.
     *
     * @param id  l'identifiant du service
     * @param nom le nom du service
     */
    public Service(int id, String nom) {
        this.id = id;
        this.nom = nom;
    }

    // ------------------------------------
    // GETTERS
    // ------------------------------------
    /**
     * Retourne l'identifiant du service.
     *
     * @return l'identifiant du service
     */
    public int getId() {
        return this.id;
    }

    /**
     * Retourne le nom du service.
     *
     * @return le nom du service
     */
    public String getNom() {
        return this.nom;
    }

    /**
     * Retourne la description du service.
     *
     * @return la description du service
     */
    public String getDescription() {
        return this.description;
    }

    // ------------------------------------
    // SETTERS
    // ------------------------------------
    /**
     * Définit l'identifiant du service.
     *
     * @param id le nouvel identifiant du service
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Définit le nom du service.
     *
     * @param nom le nouveau nom du service
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * Définit la description du service.
     *
     * @param description la nouvelle description du service
     */
    public void setDescription(String description) {
        this.description = description;
    }

    // ---------------------------
    // METHODES
    // ---------------------------
    /**
     * Renvoie une représentation textuelle du service.
     *
     * @return une chaîne décrivant le service
     */
    public String toString() {
        return "Service " + this.nom + ".\n";
    }
}
