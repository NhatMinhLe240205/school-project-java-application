package modeles;

import java.io.Serializable;
import java.util.ArrayList;

/**
 * Classe abstraite représentant une maison dans le système.
 * <p>
 * Une maison peut être une maison résidentielle ou la maison internationale. 
 * Elle possède des restaurants universitaires, des événements, un directeur 
 * et des coordonnées GPS.
 * </p>
 */
public abstract class Maison implements Serializable {

    private static final long serialVersionUID = 1L;
    // ------------------------------------
    // ATTRIBUTS
    // ------------------------------------

    protected ArrayList<RestosU> restosU;
    protected ArrayList<Evenement> evenements;
    protected Directeur directeur;
    protected double gpsX;
    protected double gpsY;

    // ------------------------------------
    // CONSTRUCTEUR
    // ------------------------------------
    /**
     * Constructeur par défaut de Maison.
     * <p>
     * Initialise les listes de restaurants universitaires et d'événements.
     * </p>
     */
    public Maison() {
        restosU = new ArrayList<RestosU>();
        evenements = new ArrayList<Evenement>();
    }

    /**
     * Constructeur de Maison avec coordonnées GPS.
     * 
     * @param gpsX la coordonnée X
     * @param gpsY la coordonnée Y
     */
    public Maison(double gpsX, double gpsY) {
        restosU = new ArrayList<RestosU>();
        evenements = new ArrayList<Evenement>();
    };

    // ------------------------------------
    // GETTERS
    // ------------------------------------
    /**
     * Retourne un restaurant universitaire en fonction de son index.
     *
     * @param index l'index du restaurant universitaire
     * @return le restaurant universitaire correspondant
     */
    public RestosU getRestosU(int index) {
        return restosU.get(index);
    }

    /**
     * Retourne un événement en fonction de son index.
     *
     * @param index l'index de l'événement
     * @return l'événement correspondant
     */
    public Evenement getEvenement(int index) {
        return evenements.get(index);
    }

    /**
     * Retourne le directeur de la maison.
     *
     * @return le directeur
     */
    public Directeur getDirecteur() {
        return this.directeur;
    }

    /**
     * Retourne la coordonnée GPS X.
     *
     * @return la coordonnée X
     */
    public double getGpsX() {
        return this.gpsX;
    }

    /**
     * Retourne la coordonnée GPS Y.
     *
     * @return la coordonnée Y
     */
    public double getGpsY() {
        return this.gpsY;
    }

    /**
     * Retourne le nom de la maison.
     *
     * @return le nom de la maison
     */
    public abstract String getNom();

    /**
     * Retourne la liste des restaurants universitaires.
     *
     * @return la liste des restaurants universitaires
     */
    public ArrayList<RestosU> getRestosU() {
        return restosU;
    }

    /**
     * Retourne une liste de restaurants universitaires entre deux index.
     *
     * @param debut l'index de début
     * @param fin l'index de fin
     * @return la liste de restaurants universitaires
     */
    public ArrayList<RestosU> getRestosU(int debut, int fin) {
        return restosU;
    }

    // ------------------------------------
    // SETTERS
    // ------------------------------------
    /**
     * Définit la coordonnée GPS X.
     *
     * @param gpsX la nouvelle coordonnée X
     */
    public void setGpsX(double gpsX) {
        this.gpsX = gpsX;
    }

    /**
     * Définit la coordonnée GPS Y.
     *
     * @param gpsY la nouvelle coordonnée Y
     */
    public void setGpsY(double gpsY) {
        this.gpsY = gpsY;
    }

    /**
     * Définit le directeur de la maison.
     *
     * @param directeur le directeur à assigner
     */
    public void setDirecteur(Directeur directeur) {
        this.directeur = directeur;
    }

    // ------------------------------------
    // METHODES
    // ------------------------------------
    /**
     * Ajoute un directeur à la maison et lui assigne cette maison.
     *
     * @param directeur le directeur à ajouter
     */
    public void ajouterDirecteur(Directeur directeur) {
        setDirecteur(directeur);
        directeur.setMaison(this);
    }

    /**
     * Ajoute un restaurant universitaire à la maison et lui assigne cette maison.
     *
     * @param resto le restaurant universitaire à ajouter
     */
    public void ajouterRestosU(RestosU resto) {
        restosU.add(resto);
        resto.setMaison(this);
    }

    /**
     * Ajoute un événement à la maison et lui assigne cette maison.
     *
     * @param evenement l'événement à ajouter
     */
    public void ajouterEvenement(Evenement evenement) {
        evenements.add(evenement);
        evenement.setMaison(this);
    }

}
