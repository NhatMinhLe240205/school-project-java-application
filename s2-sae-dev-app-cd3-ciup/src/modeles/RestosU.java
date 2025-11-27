package modeles;

import java.io.Serializable;
import java.util.*;

/**
 * Classe représentant un restaurant universitaire (RestoU).
 * <p>
 * Un RestoU est associé à une maison et propose plusieurs menus.
 * Il possède un nom, une capacité et un type.
 * </p>
 */
public class RestosU implements Serializable {
    // ---------------------------
    // ATTRIBUTS
    // ---------------------------
    private static final long serialVersionUID = 1L;

    private ArrayList<Menu> menus;
    private Maison maison;
    private String nom;
    private int capacite;
    private String type;

    // ---------------------------
    // CONSTRUCTEUR
    // ---------------------------
    /**
     * Constructeur permettant de créer un restaurant universitaire.
     *
     * @param maison   la maison à laquelle le restaurant est associé
     * @param nom      le nom du restaurant
     * @param capacite la capacité maximale du restaurant
     * @param type     le type de restaurant (ex: self, cafétéria...)
     */
    public RestosU(Maison maison, String nom, int capacite, String type) {
        menus = new ArrayList<Menu>();
        maison.ajouterRestosU(this);
        this.maison = maison;
        this.nom = nom;
        this.capacite = capacite;
        this.type = type;
    }

    // ---------------------------
    // METHODES
    // ---------------------------
    /**
     * Ajoute un menu au restaurant universitaire.
     *
     * @param menu le menu à ajouter
     * @throws IllegalArgumentException si le menu est null
     */
    public void ajouterMenu(Menu menu) {
        if (menu == null) {
            throw new IllegalArgumentException("Impossible d'ajouter un menu null à un RestoU.");
        }
        menus.add(menu);
    }

    /**
     * Supprime un menu de la liste des menus du restaurant.
     *
     * @param index la position du menu à supprimer
     */
    public void supprimerMenu(int index) {
        menus.remove(index);
    }

    /**
     * Renvoie une représentation textuelle du restaurant universitaire.
     *
     * @return une chaîne décrivant le restaurant et ses caractéristiques
     */
    public String toString() {
        String output = "Restaurant universitaire " + this.nom + " de type " + this.type + ". Situé dans la "
                + maison.getNom() + ". Capacité de " + this.capacite + " personnes. " + "Propose " + menus.size()
                + " menus.\n";
        return output;
    }

    // ------------------------------------
    // SETTERS
    // ------------------------------------
    /**
     * Définit le nom du restaurant universitaire.
     *
     * @param nom le nouveau nom du restaurant
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * Définit la capacité du restaurant universitaire.
     *
     * @param capacite la capacité maximale
     * @throws IllegalArgumentException si la capacité est négative
     */
    public void setCapacite(int capacite) {
        if (capacite < 0) {
            throw new IllegalArgumentException("La capacité d'un restoU doit être strictement positive.");
        }
        this.capacite = capacite;
    }

    /**
     * Définit le type du restaurant universitaire.
     *
     * @param type le type du restaurant (ex: self, cafétéria...)
     */
    public void setType(String type) {
        this.type = type;
    }

    /**
     * Définit la maison à laquelle le restaurant est associé.
     *
     * @param maison la maison à associer
     */
    public void setMaison(Maison maison) {
        this.maison = maison;
        maison.getRestosU().add(this);
    }

    // ------------------------------------
    // GETTERS
    // ------------------------------------
    /**
     * Retourne un menu spécifique du restaurant par son index.
     *
     * @param index l'index du menu dans la liste
     * @return le menu correspondant
     */
    public Menu getMenu(int index) {
        return menus.get(index);
    }

    /**
     * Retourne la maison à laquelle le restaurant est associé.
     *
     * @return la maison
     */
    public Maison getMaison() {
        return this.maison;
    }

    /**
     * Retourne la liste des menus proposés par le restaurant.
     *
     * @return une liste de menus
     */
    public ArrayList<Menu> getMenus() {
        return this.menus;
    }

}
