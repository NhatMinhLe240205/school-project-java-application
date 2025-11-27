package modeles;

import java.io.Serializable;

/**
 * Classe représentant un plat.
 * <p>
 * Un plat est associé à un menu et possède un nom ainsi qu'un prix.
 * </p>
 */
public class Plat implements Serializable {
    // ------------------------------------
    // ATTRIBUTS
    // ------------------------------------
    private static final long serialVersionUID = 1L;

    private Menu menu;
    private String nom;
    private int prix;

    // ------------------------------------
    // CONSTRUCTEUR
    // ------------------------------------
    /**
     * Constructeur permettant d'initialiser un plat avec un menu, un nom et un prix.
     *
     * @param menu le menu auquel le plat est associé
     * @param nom  le nom du plat
     * @param prix le prix du plat
     */
    public Plat(Menu menu, String nom, int prix) {
        this.menu = menu;
        this.nom = nom;
        this.prix = prix;
    }

    /**
     * Constructeur par défaut.
     */
    public Plat() {
    }

    // ------------------------------------
    // GETTERS
    // ------------------------------------
    /**
     * Retourne le menu associé au plat.
     *
     * @return le menu associé
     */
    public Menu getMenu() {
        return this.menu;
    }

    /**
     * Retourne le prix du plat.
     *
     * @return le prix du plat
     */
    public int getPrix() {
        return prix;
    }

    /**
     * Retourne le nom du plat.
     *
     * @return le nom du plat
     */
    public String getNom() {
        return this.nom;
    }

    // ------------------------------------
    // SETTERS
    // ------------------------------------
    /**
     * Définit le nom du plat.
     *
     * @param nom le nouveau nom du plat
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * Définit le prix du plat.
     *
     * @param prix le nouveau prix du plat
     * @throws IllegalArgumentException si le prix est négatif
     */
    public void setPrix(int prix) {
        if (prix < 0) {
            throw new IllegalArgumentException("Le prix ne peut pas être négatif.");
        }
        this.prix = prix;
    }

    /**
     * Définit le menu associé au plat.
     *
     * @param m le menu auquel associer le plat
     */
    public void setMenu(Menu m) {
        this.menu = m;
    }

    // ------------------------------------
    // METHODES
    // ------------------------------------
    /**
     * Renvoie une représentation textuelle du plat.
     *
     * @return une chaîne décrivant le plat et son menu
     */
    public String toString() {
        return "Plat " + this.nom + ". Compris dans le menu " + menu.getType() + ". " + this.prix + " euros. " + '\n';
    }

}
