package modeles;

import java.awt.List;
import java.io.Serializable;
import java.util.ArrayList;

/**
 * La classe ListeDAttente gère une liste d'étudiants en attente.
 * 
 * <p>
 * Elle génère et stocke une liste d'étudiants en attente d'attribution à une maison.
 * Chaque étudiant en attente possède des informations supplémentaires telles que son email,
 * son numéro de téléphone et une description.
 * </p>
 */
public class ListeDAttente implements Serializable {

    private static final long serialVersionUID = 1L;

    // ------------------------------------
    // CONSTRUCTEUR
    // ------------------------------------
    /**
     * Constructeur de ListeDAttente.
     * <p>
     * Initialise la liste des étudiants en attente en générant des données.
     * </p>
     */
    public ListeDAttente() {
        genererListe();
    }

    // ------------------------------------
    // ATTRIBUTS
    // ------------------------------------
    private ArrayList<EtudiantAttente> etudiants;

    // ------------------------------------
    // GETTERS
    // ------------------------------------
    /**
     * Retourne la liste des étudiants en attente.
     *
     * @return une liste d'étudiants en attente
     */
    public ArrayList<EtudiantAttente> getListAttentes() {
        return etudiants;
    }

    // ------------------------------------
    // METHODES
    // ------------------------------------
    /**
     * Génère une liste de 100 étudiants en attente avec des données simulées.
     */
    public void genererListe() {
        etudiants = new ArrayList<EtudiantAttente>();
        for (int i = 0; i < 100; i++) {
            Etudiant e = genererEtudiant();
            EtudiantAttente etudiant = new EtudiantAttente(e, 1, 1, 1);
            etudiant.setEmail(e.getId() + "@gmail.com");
            etudiant.setMobile(i * 10000);
            etudiant.setDescription("Description de " + e.getId());
            etudiants.add(etudiant);
        }
    }

    /**
     * Génère un étudiant en attente avec des données simulées.
     *
     * @return un étudiant en attente
     */
    public EtudiantAttente genererEtudiantAttente() {
        Etudiant e = genererEtudiant();
        EtudiantAttente etudiant = new EtudiantAttente(e, 1, 1, 1);
        etudiant.setEmail(e.getId() + "@gmail.com");
        etudiant.setMobile((int) (Math.random() * 10000000));
        etudiant.setDescription("Description de " + e.getId());
        return etudiant;
    }

    /**
     * Génère un étudiant avec des informations aléatoires.
     *
     * @return un étudiant généré
     */
    static private Etudiant genererEtudiant() {
        Etudiant etudiant = new Etudiant();
        int mois = (int) (Math.random() * 12) + 1;
        int jour = (int) (Math.random() * 31) + 1;
        etudiant.setId((int) (Math.random() * 100000) + 1);
        etudiant.setNom(FactoryCIUP.NOMS.get((int) (Math.random() * FactoryCIUP.NOMS.size())));
        etudiant.setPrenom(FactoryCIUP.PRENOMS.get((int) (Math.random() * FactoryCIUP.PRENOMS.size())));
        etudiant.setJourNaissance(jour);
        etudiant.setMoisNaissance(mois);
        etudiant.setAnneeNaissance((int) ((Math.random() * 20) + (2006 - 20)));
        etudiant.setNationalite(FactoryCIUP.NATIONALITES.get((int) (Math.random() * FactoryCIUP.NATIONALITES.size())));
        etudiant.setChambre("" + ((int) (Math.random() * 10) * 100 + ((int) Math.random() * 20) + 1));
        String niveau = "Bac+ ";
        niveau += (int) (Math.random() * 8) + 1;
        etudiant.setNiveau(niveau);
        return etudiant;
    }
}
