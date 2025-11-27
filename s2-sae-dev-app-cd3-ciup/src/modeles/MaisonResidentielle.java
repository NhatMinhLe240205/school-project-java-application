package modeles;

import java.io.Serializable;
import java.util.*;

/**
 * Classe représentant une maison résidentielle.
 * <p>
 * Une maison résidentielle contient des étudiants et dispose d'une liste d'attente.
 * Elle est caractérisée par un identifiant, un nom, un nombre de chambres et une nationalité.
 * </p>
 */
public class MaisonResidentielle extends Maison implements Serializable {

    // ------------------------------------
    // ATTRIBUTS
    // ------------------------------------

    private static final long serialVersionUID = 1L;

    private int id;
    private String nom;
    private int nbChambres;
    private ArrayList<Etudiant> etudiants;
    private String nationalite;
    private ListeDAttente listeDAttente;

    // ------------------------------------
    // CONSTRUCTEUR
    // ------------------------------------
    /**
     * Constructeur par défaut de MaisonResidentielle.
     * <p>
     * Initialise les listes d'étudiants et la liste d'attente.
     * </p>
     */
    public MaisonResidentielle() {
        super();
        etudiants = new ArrayList<Etudiant>();
        listeDAttente = new ListeDAttente();
    }

    /**
     * Constructeur complet de MaisonResidentielle.
     * 
     * @param id          l'identifiant de la maison
     * @param nom         le nom de la maison
     * @param directeur   le directeur de la maison
     * @param gpsX        coordonnée X de la maison
     * @param gpsY        coordonnée Y de la maison
     * @param nbChambres  nombre de chambres disponibles
     * @param nationalite nationalité des étudiants accueillis
     */
    public MaisonResidentielle(int id, String nom, Directeur directeur, double gpsX, double gpsY, int nbChambres,
            String nationalite) {
        super(gpsX, gpsY);
        this.id = id;
        this.nom = nom;
        this.nbChambres = nbChambres;
        this.nationalite = nationalite;
        this.etudiants = new ArrayList<Etudiant>();
    }

    // ------------------------------------
    // METHODES
    // ------------------------------------
    /**
     * Ajoute un étudiant à la maison et lui assigne cette maison.
     *
     * @param etudiant l'étudiant à ajouter
     */
    public void ajouterEtudiant(Etudiant etudiant) {
        etudiants.add(etudiant);
        etudiant.setMaison(this);
    }

    /**
     * Renvoie une représentation textuelle de la maison résidentielle.
     *
     * @return une chaîne décrivant la maison et ses caractéristiques
     */
    public String toString() {
        String output = this.nom + "." + " Située aux coordonnées " + this.gpsX + "/" + this.gpsY + ". "
                + "Dirigée par " + this.directeur.getNom() + " " + this.directeur.getPrenom() + ". " + "Propose "
                + restosU.size() + " RestosU. " + "Organise " + evenements.size() + " événements. " + "Contient "
                + etudiants.size() + " étudiants.\n";
        return output;
    }

    // ------------------------------------
    // GETTERS
    // ------------------------------------
    /**
     * Retourne la liste d'attente des étudiants.
     *
     * @return la liste d'attente
     */
    public ListeDAttente getListeDAttente() {
        return this.listeDAttente;
    }

    /**
     * Retourne l'identifiant de la maison.
     *
     * @return l'identifiant
     */
    public int getId() {
        return this.id;
    }

    /**
     * Retourne le nom de la maison.
     *
     * @return le nom de la maison
     */
    public String getNom() {
        return this.nom;
    }

    /**
     * Retourne le nombre de chambres disponibles.
     *
     * @return le nombre de chambres
     */
    public int getNbChambres() {
        return this.nbChambres;
    }

    /**
     * Retourne la nationalité des étudiants accueillis dans cette maison.
     *
     * @return la nationalité des étudiants
     */
    public String getNationalite() {
        return this.nationalite;
    }

    /**
     * Retourne un étudiant de la maison par son index.
     *
     * @param index l'index de l'étudiant
     * @return l'étudiant correspondant
     */
    public Etudiant getEtudiant(int index) {
        return etudiants.get(index);
    }

    // ------------------------------------
    // SETTERS
    // ------------------------------------
    /**
     * Définit l'identifiant de la maison.
     *
     * @param id le nouvel identifiant
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Définit le nom de la maison.
     *
     * @param nom le nouveau nom
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * Définit le nombre de chambres disponibles.
     *
     * @param nbChambres le nouveau nombre de chambres
     */
    public void setNbChambres(int nbChambres) {
        this.nbChambres = nbChambres;
    }

    /**
     * Définit la nationalité des étudiants accueillis.
     *
     * @param nationalite la nouvelle nationalité
     */
    public void setNationalite(String nationalite) {
        this.nationalite = nationalite;
    }

    /**
     * Retourne la taille de la liste des étudiants présents dans la maison.
     *
     * @return le nombre total d'étudiants
     */
    public int getSize() {
        return etudiants.size();
    }

    /**
     * Supprime un étudiant de la maison en fonction de son index.
     *
     * @param index l'index de l'étudiant à supprimer
     */
    public void supprimeEtudiant(int index) {
        etudiants.remove(index);
    }

}
