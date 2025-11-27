package ciupTests;
import modeles.*;

public class FactoryCIUPTest {
    
    public static void creerCIUP_CreateInstanceOfCIUP_NoException() {
        CIUP ciup = FactoryCIUP.creerCIUP();
        assert ciup instanceof CIUP : "L'objet créé n'est pas une instance de CIUP";
        assert ciup.getMaison(0).getNom() == FactoryCIUP.NOM_MAISON1 : "Maison doit être MAISON1";
        assert ciup.getMaison(1).getNom() == FactoryCIUP.NOM_MAISON2 : "Maison doit être MAISON2";
        assert ciup.getMaison(2).getNom() == FactoryCIUP.NOM_MAISON3 : "Maison doit être MAISON3";
        assert ciup.getMaison(3).getNom() == FactoryCIUP.NOM_MAISON4 : "Maison doit être MAISON4";
        assert ciup.getMaisonInternationale().getNom() == FactoryCIUP.NOM_MAISON_INTERNATIONALE : "Maison doit être MAISON INTERNATIONALE";
        assert ciup.getMaison(0).getDirecteur() != null : "Directeur de la maison ne doit pas être nul";
        assert ciup.getMaison(1).getDirecteur() != null : "Directeur de la maison ne doit pas être nul";
        assert ciup.getMaison(2).getDirecteur() != null : "Directeur de la maison ne doit pas être nul";
        assert ciup.getMaison(3).getDirecteur() != null : "Directeur de la maison ne doit pas être nul";
        assert ciup.getMaisonInternationale().getDirecteur() != null : "Directeur de la maison internationale ne doit pas être nul";
        assert ciup.getMaison(0).getEvenement(0) != null : "Événement de la maison ne doit pas être nul";
        assert ciup.getMaison(1).getEvenement(0) != null : "Événement de la maison ne doit pas être nul";
        assert ciup.getMaison(2).getEvenement(0) != null : "Événement de la maison ne doit pas être nul";
        assert ciup.getMaison(3).getEvenement(0) != null : "Événement de la maison ne doit pas être nul";
        assert ciup.getMaisonInternationale().getEvenement(0) != null : "Événement de la maison internationale ne doit pas être nul";
        assert ciup.getMaison(0).getRestosU(0) != null : "RestoU de la maison ne doit pas être nul";
        assert ciup.getMaison(1).getRestosU(0) != null : "RestoU de la maison ne doit pas être nul";
        assert ciup.getMaison(2).getRestosU(0) != null : "RestoU de la maison ne doit pas être nul";
        assert ciup.getMaison(3).getRestosU(0) != null : "RestoU de la maison ne doit pas être nul";
        assert ciup.getMaisonInternationale().getRestosU(0) != null : "RestoU de la maison internationale ne doit pas être nul";
        assert ciup.getMaison(0).getRestosU(0).getMenu(0) != null : "Menu de la maison ne doit pas être nul";
        assert ciup.getMaison(1).getRestosU(0).getMenu(0) != null : "Menu de la maison ne doit pas être nul";
        assert ciup.getMaison(2).getRestosU(0).getMenu(0) != null : "Menu de la maison ne doit pas être nul";
        assert ciup.getMaison(3).getRestosU(0).getMenu(0) != null : "Menu de la maison ne doit pas être nul";
        assert ciup.getMaisonInternationale().getRestosU(0).getMenu(0) != null : "Menu de la maison internationale ne doit pas être nul";
        assert ciup.getMaison(0).getRestosU(0).getMenu(0).getPlat(0) != null : "Plat de la maison ne doit pas être nul";
        assert ciup.getMaison(1).getRestosU(0).getMenu(0).getPlat(0) != null : "Plat de la maison ne doit pas être nul";
        assert ciup.getMaison(2).getRestosU(0).getMenu(0).getPlat(0) != null : "Plat de la maison ne doit pas être nul";
        assert ciup.getMaison(3).getRestosU(0).getMenu(0).getPlat(0) != null : "Plat de la maison ne doit pas être nul";
        assert ciup.getMaisonInternationale().getRestosU(0).getMenu(0).getPlat(0) != null : "Plat de la maison internationale ne doit pas être nul";
        System.out.println("Test passed: creerCIUP creates a valid instance of CIUP.");
    }

    public static void runTest() {
        creerCIUP_CreateInstanceOfCIUP_NoException();
    }
    public static void main(String[] args) {
        runTest();
        System.out.println("All tests passed.");
    }
}
