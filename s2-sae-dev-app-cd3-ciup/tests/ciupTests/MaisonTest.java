package ciupTests;
import modeles.*;

public class MaisonTest {
    private static int testsReussis = 0;
    private static final int TOTAL_TESTS = 8;

    private static void ajouterRestosU_Normal_Eteajoute() {
        try {
            MaisonResidentielle n = new MaisonResidentielle();
            n.ajouterRestosU(new RestosU(n, null, 0, null));
            assert n.getRestosU(0) instanceof RestosU : "RestosU non ajouté dans MaisonResidentielle";
            MaisonInternationale m = new MaisonInternationale();
            m.ajouterRestosU(new RestosU(n, null, 0, null));
            assert m.getRestosU(0) instanceof RestosU : "RestosU non ajouté dans MaisonInternationale";
            testsReussis++;
        } catch (AssertionError e) {
            System.out.println("ÉCHEC - " + e.getMessage());
            throw e;
        }
    }

    private static void ajouterEvenment_Normal_Eteajoute() {
        try {
            MaisonResidentielle n = new MaisonResidentielle();
            n.ajouterEvenement(new Evenement());
            assert n.getEvenement(0) instanceof Evenement : "Evenement non ajouté dans MaisonResidentielle";
            MaisonInternationale m = new MaisonInternationale();
            m.ajouterEvenement(new Evenement());
            assert m.getEvenement(0) instanceof Evenement : "Evenement non ajouté dans MaisonInternationale";
            testsReussis++;
        } catch (AssertionError e) {
            System.out.println("ÉCHEC - " + e.getMessage());
            throw e;
        }
    }

    private static void ajouterDirecteur_Normal_ReturnDirecteur() {
        try {
            MaisonResidentielle n = new MaisonResidentielle();
            n.ajouterDirecteur(new Directeur());
            assert n.getDirecteur() instanceof Directeur : "Directeur non ajouté dans MaisonResidentielle";
            MaisonInternationale m = new MaisonInternationale();
            m.ajouterDirecteur(new Directeur());
            assert m.getDirecteur() instanceof Directeur : "Directeur non ajouté dans MaisonInternationale";
            testsReussis++;
        } catch (AssertionError e) {
            System.out.println("ÉCHEC - " + e.getMessage());
            throw e;
        }
    }

    private static void setGpsX1_Normal_GpsXFixePar1() {
        try {
            MaisonResidentielle n = new MaisonResidentielle();
            n.setGpsX(1);
            assert n.getGpsX() == 1 : "Mauvaise valeur GPS X dans MaisonResidentielle";
            MaisonInternationale m = new MaisonInternationale();
            m.setGpsX(1);
            assert m.getGpsX() == 1 : "Mauvaise valeur GPS X dans MaisonInternationale";
            testsReussis++;
        } catch (AssertionError e) {
            System.out.println("ÉCHEC - " + e.getMessage());
            throw e;
        }
    }

    private static void setGpsX50_Normal_GpsXFixePar50() {
        try {
            MaisonResidentielle n = new MaisonResidentielle();
            n.setGpsX(50);
            assert n.getGpsX() == 50 : "Mauvaise valeur GPS X dans MaisonResidentielle";
            MaisonInternationale m = new MaisonInternationale();
            m.setGpsX(50);
            assert m.getGpsX() == 50 : "Mauvaise valeur GPS X dans MaisonInternationale";
            testsReussis++;
        } catch (AssertionError e) {
            System.out.println("ÉCHEC - " + e.getMessage());
            throw e;
        }
    }

    private static void setGpsY1_Normal_GpsYFixePar1() {
        try {
            MaisonResidentielle n = new MaisonResidentielle();
            n.setGpsY(1);
            assert n.getGpsY() == 1 : "Mauvaise valeur GPS Y dans MaisonResidentielle";
            MaisonInternationale m = new MaisonInternationale();
            m.setGpsY(1);
            assert m.getGpsY() == 1 : "Mauvaise valeur GPS Y dans MaisonInternationale";
            testsReussis++;

        } catch (AssertionError e) {
            System.out.println("ÉCHEC - " + e.getMessage());
            throw e;
        }
    }

    private static void setGpsY50_Normal_GpsYFIxePar50() {
        try {
            MaisonResidentielle n = new MaisonResidentielle();
            n.setGpsY(50);
            assert n.getGpsY() == 50 : "Mauvaise valeur GPS Y dans MaisonResidentielle";
            MaisonInternationale m = new MaisonInternationale();
            m.setGpsY(50);
            assert m.getGpsY() == 50 : "Mauvaise valeur GPS Y dans MaisonInternationale";
            testsReussis++;
        } catch (AssertionError e) {
            System.out.println("ÉCHEC - " + e.getMessage());
            throw e;
        }
    }

    private static void setDirecteur_Normal_DirecteurFixe() {
        try {
            MaisonResidentielle n = new MaisonResidentielle();
            n.setDirecteur(new Directeur());
            assert n.getDirecteur() instanceof Directeur : "Directeur non défini";
            testsReussis++;
        } catch (AssertionError e) {
            System.out.println("ÉCHEC - " + e.getMessage());
            throw e;
        }
    }
    
    private static void runTest() {
        ajouterRestosU_Normal_Eteajoute();
        ajouterEvenment_Normal_Eteajoute();
        ajouterDirecteur_Normal_ReturnDirecteur();
		setDirecteur_Normal_DirecteurFixe();
		setGpsX1_Normal_GpsXFixePar1();
		setGpsX50_Normal_GpsXFixePar50();
		setGpsY1_Normal_GpsYFixePar1();
		setGpsY50_Normal_GpsYFIxePar50();
        
        System.out.println("\n " + testsReussis + "/" + TOTAL_TESTS + " tests réussis !");
    }

    public static void main(String[] args) {
        try {
            runTest();
        } catch (AssertionError e) {
            System.out.println(" " + testsReussis + "/" + TOTAL_TESTS + " tests réussis");
            System.exit(1);
        }
    }
}