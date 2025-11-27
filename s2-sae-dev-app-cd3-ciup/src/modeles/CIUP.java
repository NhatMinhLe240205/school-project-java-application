package modeles;

import java.io.Serializable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.util.*;

/**
 * La classe CIUP représente le modèle de l'application et gère
 * une collection de maisons (résidentielles et internationales).
 * Elle est sérialisable afin de permettre la sauvegarde et la reprise de l'état de l'application.
 * 
 * @author 
 */
public class CIUP implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final String CHEMIN_FICHIER = "ciup.dat";

    // ------------------------------------
    // ATTRIBUTS
    // ------------------------------------
    /** La maison internationale associée à la CIUP */
    private MaisonInternationale maisonInternationale;
    /** La liste des maisons résidentielles de la CIUP */
    private ArrayList<MaisonResidentielle> listeMaison;

    // ------------------------------------
    // CONSTRUCTEUR
    // ------------------------------------
    /**
     * Constructeur de la CIUP.
     * <p>
     * Initialise la liste des maisons résidentielles.
     * </p>
     */
    public CIUP() {
        listeMaison = new ArrayList<>();
    }

    // ------------------------------------
    // METHODES
    // ------------------------------------
    /**
     * Point d'entrée de l'application pour tester la sérialisation et désérialisation de la CIUP.
     * <p>
     * Lors du premier lancement, la CIUP est créée et sérialisée dans le fichier "ciup.dat".
     * Lors des lancements suivants, la CIUP est lue depuis le fichier.
     * </p>
     *
     * @param args les arguments de la ligne de commande (non utilisés ici)
     * @throws IOException            si un problème d'entrée/sortie survient
     * @throws ClassNotFoundException si la classe CIUP n'est pas trouvée lors de la désérialisation
     */
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        File file = new File(CHEMIN_FICHIER);
        CIUP ciup;

        if (!file.exists()) {
            // Création et sérialisation
            ciup = FactoryCIUP.creerCIUP();
            System.out.println("Le fichier ciup.dat n'existe pas !");
            System.out.println("Création de la CIUP et sérialisation…");
            System.out.println(ciup);

            // Sérialisation sur le disque
            try (FileOutputStream fos = new FileOutputStream(file); ObjectOutputStream oos = new ObjectOutputStream(fos)) {
                oos.writeObject(ciup);
            }
            System.out.println("Enregistrement dans ciup.dat terminé.");
        } else {
            // Désérialisation
            System.out.println("Le fichier ciup.dat existe !");
            System.out.println("Lecture et reconstruction de la CIUP…");
            try (FileInputStream fis = new FileInputStream(file); ObjectInputStream ois = new ObjectInputStream(fis)) {
                ciup = (CIUP) ois.readObject();
            }
            System.out.println("Affichage de l'objet CIUP reconstitué :");
            System.out.println(ciup);
        }
    }

    /**
     * Renvoie une représentation textuelle de la CIUP.
     *
     * @return le texte décrivant la liste des maisons de la CIUP
     */
    @Override
    public String toString() {
        StringBuilder output = new StringBuilder("Liste des maisons de la CIUP :\n");
        for (MaisonResidentielle maison : listeMaison) {
            output.append(maison.toString()).append("\n");
        }
        return output.toString();
    }

    // ------------------------------------
    // GETTERS
    // ------------------------------------
    /**
     * Renvoie la maison résidentielle à l'index spécifié.
     *
     * @param i l'index de la maison recherchée
     * @return la maison résidentielle à la position donnée
     */
    public MaisonResidentielle getMaison(int i) {
        return listeMaison.get(i);
    }

    /**
     * Renvoie la maison internationale associée.
     *
     * @return la maison internationale
     */
    public MaisonInternationale getMaisonInternationale() {
        return maisonInternationale;
    }

    /**
     * Renvoie la liste des maisons résidentielles.
     *
     * @return la liste des maisons
     */
    public ArrayList<MaisonResidentielle> getListeMaison() {
        return listeMaison;
    }

    // ------------------------------------
    // SETTERS
    // ------------------------------------
    /**
     * Définit la maison internationale.
     *
     * @param maisonInternationale la maison internationale à associer
     */
    public void setMaisonInternationale(MaisonInternationale maisonInternationale) {
        this.maisonInternationale = maisonInternationale;
    }

    /**
     * Ajoute une maison résidentielle à la CIUP.
     * <p>
     * Lève une exception si la maison est null.
     * </p>
     *
     * @param m la maison résidentielle à ajouter
     * @throws IllegalArgumentException si la maison est null
     */
    public void ajouterMaison(MaisonResidentielle m) {
        if (m == null) {
            throw new IllegalArgumentException("Impossible d'ajouter une maison null à la CIUP.");
        }
        listeMaison.add(m);
    }

    /**
     * Supprime une maison résidentielle de la CIUP.
     *
     * @param m la maison résidentielle à supprimer
     */
    public void supprimerMaison(MaisonResidentielle m) {
        listeMaison.remove(m);
    }
}
