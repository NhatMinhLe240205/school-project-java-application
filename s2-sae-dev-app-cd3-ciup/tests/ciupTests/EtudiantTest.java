package ciupTests;
import modeles.*;

public class EtudiantTest {
    
        // Testing the setters and getters with valid parameters
		private static void setters_ValidInput_NoExceptionThrown() {
        	Directeur directeur = new Directeur();
            MaisonResidentielle maison = new MaisonResidentielle(1, "Maison A", directeur, 48.8, 2.3, 100, "Adresse Test");
            Etudiant personne = new Etudiant();
            personne.setNom("Martin");
            personne.setPrenom("Pierre");
            personne.setAnneeNaissance(1985);
            personne.setMoisNaissance(6);
            personne.setJourNaissance(20);
            personne.setMaison(maison);
            personne.setId(1);
            personne.setNationalite("Française");
            personne.setChambre("A101");
            personne.setNiveau("Licence");
            personne.setFormation("Informatique");
            assert personne.getId() == 1 : "ID should be 1";
            assert personne.getNom().equals("Martin") : "Nom should be Martin";
            assert personne.getPrenom().equals("Pierre") : "Prenom should be Pierre";
            assert personne.getAnneeNaissance() == 1985 : "Annee de naissance should be 1985";
            assert personne.getMoisNaissance() == 6 : "Mois de naissance should be 6";
            assert personne.getJourNaissance() == 20 : "Jour de naissance should be 20";
            assert personne.getMaison().getNom().equals("Maison A") : "Maison should be Maison A";
            assert personne.getNationalite().equals("Française") : "Nationalite should be Française";
            assert personne.getChambre().equals("A101") : "Chambre should be A101";
            assert personne.getNiveau().equals("Licence") : "Niveau should be Licence";
            assert personne.getFormation().equals("Informatique") : "Formation should be Informatique";
            System.out.println("Test passed: setters with valid input.");
        }
    
        // Testing the setters with invalid parameters
        private static void setters_NegativeYear_ExceptionThrown() {
            try {
                Etudiant personne = new Etudiant();
                personne.setAnneeNaissance(-1985);
                assert false : "Exception should have been thrown for negative year of birth";
            } catch (IllegalArgumentException e) {
                assert true : "Exception correctly thrown for negative year of birth";
                System.out.println("Test passed: exception thrown for negative year of birth.");
            }
        }
        private static void setters_NegativeMonth_ExceptionThrown() {
            try {
                Etudiant personne = new Etudiant();
                personne.setMoisNaissance(-6);
                assert false : "Exception should have been thrown for negative month of birth";
            } catch (IllegalArgumentException e) {
                assert true : "Exception correctly thrown for negative month of birth";
                System.out.println("Test passed: exception thrown for negative month of birth.");
            }
        }
        private static void setters_NegativeDay_ExceptionThrown() {
            try {
                Etudiant personne = new Etudiant();
                personne.setJourNaissance(-20);
                assert false : "Exception should have been thrown for negative day of birth";
            } catch (IllegalArgumentException e) {
                assert true : "Exception correctly thrown for negative day of birth";
                System.out.println("Test passed: exception thrown for negative day of birth.");
            }
        }
        private static void setters_InvalidDay_ExceptionThrown() {
            try {
                Etudiant personne = new Etudiant();
                personne.setJourNaissance(32);
                assert false : "Exception should have been thrown for invalid day of birth";
            } catch (IllegalArgumentException e) {
                assert true : "Exception correctly thrown for invalid day of birth";
                System.out.println("Test passed: exception thrown for invalid day of birth.");
            }
        }
        private static void setters_InvalidMonth_ExceptionThrown() {
            try {
                Etudiant personne = new Etudiant();
                personne.setMoisNaissance(13);
                assert false : "Exception should have been thrown for invalid month of birth";
            } catch (IllegalArgumentException e) {
                assert true : "Exception correctly thrown for invalid month of birth";
                System.out.println("Test passed: exception thrown for invalid month of birth.");
            }
        }
    
        protected static void runTests() {
            setters_ValidInput_NoExceptionThrown();
            setters_NegativeYear_ExceptionThrown();
            setters_NegativeMonth_ExceptionThrown();
            setters_NegativeDay_ExceptionThrown();
            setters_InvalidDay_ExceptionThrown();
            setters_InvalidMonth_ExceptionThrown();
        }

        public static void main(String[] args) {
            runTests();
            System.out.println("All tests passed.");
        }
}
