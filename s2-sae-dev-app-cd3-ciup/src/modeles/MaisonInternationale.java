package modeles;

import java.io.Serializable;
import java.util.ArrayList;

/**
 * Classe représentant la Maison Internationale.
 * <p>
 * La Maison Internationale est un type spécifique de maison qui offre 
 * des services variés aux résidents. Elle possède des restaurants universitaires 
 * et organise des événements.
 * </p>
 */
public class MaisonInternationale extends Maison implements Serializable {

    private static final long serialVersionUID = 1L;
    // ------------------------------------
    // ATTRIBUTS
    // ------------------------------------

    private ArrayList<Service> services;

    // ------------------------------------
    // CONSTRUCTEUR
    // ------------------------------------
    /**
     * Constructeur par défaut de la Maison Internationale.
     * <p>
     * Initialise la liste des services disponibles.
     * </p>
     */
    public MaisonInternationale() {
        super();
        services = new ArrayList<Service>();
    }

    // ------------------------------------
    // GETTERS
    // ------------------------------------
    /**
     * Retourne le nom de la maison.
     *
     * @return le nom de la Maison Internationale
     */
    public String getNom() {
        return "Maison Internationale";
    }

    /**
     * Retourne un service spécifique par son index.
     *
     * @param index l'index du service dans la liste
     * @return le service correspondant
     */
    public Service getService(int index) {
        return services.get(index);
    }

    // ------------------------------------
    // METHODES
    // ------------------------------------
    /**
     * Ajoute un service à la Maison Internationale.
     *
     * @param s le service à ajouter
     */
    public void ajouterService(Service s) {
        services.add(s);
    }

    /**
     * Renvoie une représentation textuelle de la Maison Internationale.
     *
     * @return une chaîne décrivant la maison et ses caractéristiques
     */
    public String toString() {
        String output = "Maison Internationale" + ". " + " Située aux coordonnées " + this.gpsX + "-" + this.gpsY + ". "
                + "Dirigée par " + this.directeur.getNom() + ". " + "Propose " + restosU.size() + " RestosU. "
                + services.size() + " services. " + "Organise " + evenements.size() + " événements.\n";

        return output;
    }
}
