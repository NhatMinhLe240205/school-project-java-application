package ciupTests;
import modeles.*;

public class PersonneTest {

	private static void directeur_IsInstanceOfPersonne_NoException() {
        Directeur directeur = new Directeur();
        assert directeur instanceof Personne : "Directeur should be an instance of Personne";
        System.out.println("Directeur is a Personne: Test passed.");
    }

    private static void etudiant_IsInstanceOfPersonne_NoException() {
        Etudiant etudiant = new Etudiant();
        assert etudiant instanceof Personne : "Etudiant should be an instance of Personne";
        System.out.println("Etudiant is a Personne: Test passed.");
    }
    public static void main(String[] args) {
        directeur_IsInstanceOfPersonne_NoException();
        etudiant_IsInstanceOfPersonne_NoException();
        System.out.println("All tests passed.");
    }
}

