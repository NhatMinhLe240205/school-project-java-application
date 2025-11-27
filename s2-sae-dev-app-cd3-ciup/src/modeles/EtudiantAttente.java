package modeles;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * Représente une demande d'attente pour un étudiant.
 * 
 * <p>
 * Cette classe stocke l'étudiant concerné, une date (jour, mois, année) et d'autres informations
 * telles que le mobile, l'email et une description.
 * </p>
 */
public class EtudiantAttente implements Serializable {
    // ------------------------------------
    // ATTRIBUTS
    // ------------------------------------
    private static final long serialVersionUID = 1L;
    private Etudiant etudiant;
    private int jour;
    private int mois;
    private int annee;
    private int mobile;
    private String email;
    private String description;

    // ------------------------------------
    // CONSTRUCTEUR
    // ------------------------------------
    /**
     * Constructeur de la classe EtudiantAttente.
     *
     * @param e     l'étudiant concerné par l'attente
     * @param jour  le jour associé à l'attente
     * @param mois  le mois associé à l'attente
     * @param annee l'année associée à l'attente
     */
    public EtudiantAttente(Etudiant e, int jour, int mois, int annee) {
        this.etudiant = e;
        this.jour = jour;
        this.mois = mois;
        this.annee = annee;
    }

    // ------------------------------------
    // METHODES
    // ------------------------------------
    /**
     * Calcule et renvoie l'âge de l'étudiant en fonction de la date actuelle.
     *
     * @return l'âge de l'étudiant
     */
    public int getAge() {
        LocalDateTime time = LocalDateTime.now();
        int age = time.getYear() - getEtudiant().getAnneeNaissance();
        if (etudiant.getMoisNaissance() < time.getMonthValue() || 
                (etudiant.getMoisNaissance() == time.getMonthValue() && etudiant.getJourNaissance() < time.getDayOfMonth())) {
            age--;
        }
        return age;
    }

    // ------------------------------------
    // GETTERS and SETTERS
    // ------------------------------------
    /**
     * Retourne le numéro de mobile.
     *
     * @return le numéro de mobile
     */
    public int getMobile() {
        return mobile;
    }

    /**
     * Définit le numéro de mobile.
     *
     * @param mobile le numéro de mobile à définir
     */
    public void setMobile(int mobile) {
        this.mobile = mobile;
    }

    /**
     * Retourne l'email.
     *
     * @return l'email
     */
    public String getEmail() {
        return email;
    }

    /**
     * Définit l'email.
     *
     * @param email l'email à définir
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Retourne la description.
     *
     * @return la description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Définit la description.
     *
     * @param description la description à définir
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Retourne le jour associé.
     *
     * @return le jour
     */
    public int getJour() {
        return jour;
    }

    /**
     * Définit le jour associé.
     *
     * @param jour le jour à définir
     */
    public void setJour(int jour) {
        this.jour = jour;
    }

    /**
     * Retourne le mois associé.
     *
     * @return le mois
     */
    public int getMois() {
        return mois;
    }

    /**
     * Définit le mois associé.
     *
     * @param mois le mois à définir
     */
    public void setMois(int mois) {
        this.mois = mois;
    }

    /**
     * Retourne l'année associée.
     *
     * @return l'année
     */
    public int getAnnee() {
        return annee;
    }

    /**
     * Définit l'année associée.
     *
     * @param annee l'année à définir
     */
    public void setAnnee(int annee) {
        this.annee = annee;
    }

    /**
     * Retourne l'étudiant concerné.
     *
     * @return l'étudiant
     */
    public Etudiant getEtudiant() {
        return etudiant;
    }

    /**
     * Définit l'étudiant concerné.
     *
     * @param etudiant l'étudiant à définir
     */
    public void setEtudiant(Etudiant etudiant) {
        this.etudiant = etudiant;
    }

    /**
     * Retourne le nom de l'étudiant.
     *
     * @return le nom de l'étudiant
     */
    public String getNom() {
        return etudiant.getNom();
    }

    /**
     * Retourne le prénom de l'étudiant.
     *
     * @return le prénom de l'étudiant
     */
    public String getPrenom() {
        return etudiant.getPrenom();
    }

    /**
     * Retourne la nationalité de l'étudiant.
     *
     * @return la nationalité de l'étudiant
     */
    public String getNationalite() {
        return etudiant.getNationalite();
    }
}
