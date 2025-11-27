package ciupTests;

import modeles.*;

public class MaisonInternationaleTest {
    private static int testsReussis = 0;
    private static final int TOTAL_TESTS = 1;

    public static void runTest() {
        ajouterService_Normal_EteAjoute();
		System.out.println("\n " + testsReussis + "/" + TOTAL_TESTS + " tests réussis");
    }

    private static void ajouterService_Normal_EteAjoute() {
        MaisonInternationale a = new MaisonInternationale();
        a.ajouterService(new Service(1, ""));
        assert a.getService(0) instanceof Service : "Le service n'a pas été correctement ajouté";
        testsReussis++;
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