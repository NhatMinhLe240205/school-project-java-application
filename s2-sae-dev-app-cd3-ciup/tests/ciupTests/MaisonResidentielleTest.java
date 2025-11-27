package ciupTests;
import modeles.*;

public class MaisonResidentielleTest {
    private static int testsReussis = 0;
    private static final int TOTAL_TESTS = 5;

    private static void runTest() {
        ajouterEtudiant_Normal_EteAjoute();
        setId_Normal_IdFixe();
        setNom_Normal_NomFixe();
        setNbChambres_Normal_NbChambresFixe();
        setNationalite_Normal_NationaliteFixe();
        System.out.println("\n " + testsReussis + "/" + TOTAL_TESTS + " tests réussis");
    }

    private static void ajouterEtudiant_Normal_EteAjoute() {
        try {
            MaisonResidentielle n = new MaisonResidentielle();
            n.ajouterEtudiant(new Etudiant());
            assert n.getEtudiant(0) instanceof Etudiant;
            testsReussis++;
        } catch (AssertionError e) {
            System.out.println("ÉCHEC (étudiant non ajouté)");
            throw e;
        }
    }

    private static void setId_Normal_IdFixe() {
        try {
            MaisonResidentielle n = new MaisonResidentielle();
            n.setId(1);
            assert n.getId() == 1;
            testsReussis++;
        } catch (AssertionError e) {
            System.out.println("ÉCHEC (ID incorrect)");
            throw e;
        }
    }

    private static void setNom_Normal_NomFixe() {
        try {
            MaisonResidentielle n = new MaisonResidentielle();
            n.setNom("nom");
            assert n.getNom().equals("nom");
            testsReussis++;
        } catch (AssertionError e) {
            System.out.println("ÉCHEC (nom incorrect)");
            throw e;
        }
    }

    private static void setNbChambres_Normal_NbChambresFixe() {
        try {
            MaisonResidentielle n = new MaisonResidentielle();
            n.setNbChambres(1);
            assert n.getNbChambres() == 1;
            testsReussis++;
        } catch (AssertionError e) {
            System.out.println("ÉCHEC (nb chambres incorrect)");
            throw e;
        }
    }

    private static void setNationalite_Normal_NationaliteFixe() {
        try {
            MaisonResidentielle n = new MaisonResidentielle();
            n.setNationalite("nationalite");
            assert n.getNationalite().equals("nationalite");
            testsReussis++;
        } catch (AssertionError e) {
            System.out.println("ÉCHEC (nationalité incorrecte)");
            throw e;
        }
    }

    public static void main(String[] args) {
        try {
            runTest();
        } catch (AssertionError e) {
            System.out.println("\n " + testsReussis + "/" + TOTAL_TESTS + " tests réussis");
            System.exit(1);
        }
    }
}