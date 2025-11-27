package modeles;

import java.io.Serializable;
import java.util.*;

/**
 * Classe représentant un menu composé de plats.
 * <p>
 * Un menu est défini par une date (jour, mois, année) et un type (ex: déjeuner, dîner).
 * Il contient une liste de plats pouvant être ajoutés dynamiquement.
 * </p>
 */
public class Menu implements Serializable {

    private static final long serialVersionUID = 1L;

    // ------------------------------------
    // ATTRIBUTS
    // ------------------------------------
    private ArrayList<Plat> plats;
    private int jour;
    private int mois;
    private int annee;
    private String type;

    // ------------------------------------
    // CONSTRUCTEUR
    // ------------------------------------
    /**
     * Constructeur principal permettant d'initialiser un menu avec une date.
     *
     * @param jour  le jour du menu
     * @param mois  le mois du menu
     * @param annee l'année du menu
     */
    public Menu(int jour, int mois, int annee) {
        plats = new ArrayList<Plat>();
        this.jour = jour;
        this.mois = mois;
        this.annee = annee;
    }

    /**
     * Constructeur par défaut instanciant un menu vide.
     */
    public Menu() {
        plats = new ArrayList<Plat>();
    }

    // ------------------------------------
    // GETTERS
    // ------------------------------------
    /**
     * Retourne le jour du menu.
     *
     * @return le jour
     */
    public int getJour() {
        return this.jour;
    }

    /**
     * Retourne le mois du menu.
     *
     * @return le mois
     */
    public int getMois() {
        return this.mois;
    }

    /**
     * Retourne l'année du menu.
     *
     * @return l'année
     */
    public int getAnnee() {
        return this.annee;
    }

    /**
     * Retourne le type du menu (ex: déjeuner, dîner).
     *
     * @return le type du menu
     */
    public String getType() {
        return this.type;
    }

    /**
     * Retourne un plat spécifique du menu par son index.
     *
     * @param index l'index du plat dans la liste
     * @return le plat correspondant
     */
    public Plat getPlat(int index) {
        return plats.get(index);
    }

    /**
     * Retourne la liste des plats du menu.
     *
     * @return une liste de plats
     */
    public ArrayList<Plat> getPlats() {
        return this.plats;
    }

    // ------------------------------------
    // SETTERS
    // ------------------------------------
    /**
     * Définit le jour du menu.
     *
     * @param jour le jour à définir (doit être entre 1 et 31)
     * @throws IllegalArgumentException si la valeur est invalide
     */
    public void setJour(int jour) {
        if (jour < 1 || jour > 31) {
            throw new IllegalArgumentException("Jour invalide : " + jour);
        }
        this.jour = jour;
    }

    /**
     * Définit le mois du menu.
     *
     * @param mois le mois à définir (doit être entre 1 et 12)
     * @throws IllegalArgumentException si la valeur est invalide
     */
    public void setMois(int mois) {
        if (mois < 1 || mois > 12) {
            throw new IllegalArgumentException("Mois invalide : " + mois);
        }
        this.mois = mois;
    }

    /**
     * Définit l'année du menu.
     *
     * @param annee l'année à définir (doit être positive)
     * @throws IllegalArgumentException si la valeur est invalide
     */
    public void setAnnee(int annee) {
        if (annee <= 0) {
            throw new IllegalArgumentException("Année invalide : " + annee);
        }
        this.annee = annee;
    }

    /**
     * Définit le type du menu.
     *
     * @param type le type du menu (ex: déjeuner, dîner)
     */
    public void setType(String type) {
        this.type = type;
    }

    // ------------------------------------
    // METHODES
    // ------------------------------------
    /**
     * Ajoute un plat au menu.
     *
     * @param p le plat à ajouter
     * @throws IllegalArgumentException si le plat est null
     */
    public void addPlat(Plat p) {
        if (p == null) {
            throw new IllegalArgumentException("Impossible d'ajouter un plat null à un menu.");
        }
        plats.add(p);
        p.setMenu(this);
    }

    /**
     * Renvoie une représentation textuelle du menu.
     *
     * @return une chaîne décrivant le menu et ses plats
     */
    public String toString() {
        String output = "Menu " + type + " du ";
        output += jour + "/" + mois + "/" + annee + ".\n";
        output += plats.size() + " Plats. \n";
        for (Plat plat : plats) {
            output += plat.toString();
        }
        return output;
    }
}
