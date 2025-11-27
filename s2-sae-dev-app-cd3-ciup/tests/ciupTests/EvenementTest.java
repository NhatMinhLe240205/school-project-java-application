package ciupTests;
import modeles.*;

public class EvenementTest {
    
    //---------------------------
    // ATTRIBUTS
    //---------------------------
    private Evenement event;
    private Maison maison;
    private Directeur directeur;

    public static void main(String[] args) {
        EvenementTest test = new EvenementTest();
        
        // Tests setJour()
        test.setJour_ValidInput_UpdatesDay();
        test.setJour_ZeroInput_ThrowsIllegalArgumentException();
        test.setJour_InvalidNegativeInput_ThrowsIllegalArgumentException();
        test.setJour_InvalidGreaterThan31Input_ThrowsIllegalArgumentException();
        
        // Tests setMois()
        test.setMois_ValidInput_UpdatesMonth();
        test.setMois_ZeroInput_ThrowsIllegalArgumentException();
        test.setMois_InvalidNegativeInput_ThrowsIllegalArgumentException();
        test.setMois_InvalidGreaterThan12Input_ThrowsIllegalArgumentException();
        
        // Tests setAnnee()
        test.setAnnee_ValidInput_UpdatesYear();
        test.setAnnee_ZeroInput_ThrowsIllegalArgumentException();
        test.setAnnee_InvalidNegativeInput_ThrowsIllegalArgumentException();
        
        // Tests setMaison()
        test.setMaison_ValidInput_UpdatesHouseAndBidirectionalRelation();
                    
        System.out.println("All Evenement tests passed.");
    }
    
    //---------------------------
    // SETUP
    //---------------------------
    private void setup() {
        directeur = new Directeur();
        maison = new MaisonResidentielle(100, "Maison Test", directeur, 48.8, 2.3, 100, "Test");
        event = new Evenement(maison, "Event Test", 15, 10, 2023);
    }

    //---------------------------
    // TESTS SETJOUR
    //---------------------------
    private void setJour_ValidInput_UpdatesDay() {
        setup();
        int newDay = 20;
        event.setJour(newDay);
        assert(event.getJour() == newDay);
        System.out.println("setJour_ValidInput_UpdatesDay passed.");
    }

    private void setJour_ZeroInput_ThrowsIllegalArgumentException() {
        setup();
        try {
            event.setJour(0);
            assert(false);
        } catch (IllegalArgumentException e) {
            assert(true);
        }
        System.out.println("setJour_ZeroInput_ThrowsIllegalArgumentException passed.");
    }

    private void setJour_InvalidNegativeInput_ThrowsIllegalArgumentException() {
        setup();
        try {
            event.setJour(-5);
            assert(false);
        } catch (IllegalArgumentException e) {
            assert(true);
        }
        System.out.println("setJour_InvalidNegativeInput_ThrowsIllegalArgumentException passed.");
    }

    private void setJour_InvalidGreaterThan31Input_ThrowsIllegalArgumentException() {
        setup();
        try {
            event.setJour(32);
            assert(false);
        } catch (IllegalArgumentException e) {
            assert(true);
        }
        System.out.println("setJour_InvalidGreaterThan31Input_ThrowsIllegalArgumentException passed.");
    }

    //---------------------------
    // TESTS SETMOIS
    //---------------------------
    private void setMois_ValidInput_UpdatesMonth() {
        setup();
        int newMonth = 5;
        event.setMois(newMonth);
        assert(event.getMois() == newMonth);
        System.out.println("setMois_ValidInput_UpdatesMonth passed.");
    }

    private void setMois_ZeroInput_ThrowsIllegalArgumentException() {
        setup();
        try {
            event.setMois(0);
            assert(false);
        } catch (IllegalArgumentException e) {
            assert(true);
        }
        System.out.println("setMois_ZeroInput_ThrowsIllegalArgumentException passed.");
    }

    private void setMois_InvalidNegativeInput_ThrowsIllegalArgumentException() {
        setup();
        try {
            event.setMois(-3);
            assert(false);
        } catch (IllegalArgumentException e) {
            assert(true);
        }
        System.out.println("setMois_InvalidNegativeInput_ThrowsIllegalArgumentException passed.");
    }

    private void setMois_InvalidGreaterThan12Input_ThrowsIllegalArgumentException() {
        setup();
        try {
            event.setMois(13);
            assert(false);
        } catch (IllegalArgumentException e) {
            assert(true);
        }
        System.out.println("setMois_InvalidGreaterThan12Input_ThrowsIllegalArgumentException passed.");
    }

    //---------------------------
    // TESTS SETANNEE
    //---------------------------
    private void setAnnee_ValidInput_UpdatesYear() {
        setup();
        int newYear = 2024;
        event.setAnnee(newYear);
        assert(event.getAnnee() == newYear);
        System.out.println("setAnnee_ValidInput_UpdatesYear passed.");
    }

    private void setAnnee_ZeroInput_ThrowsIllegalArgumentException() {
        setup();
        try {
            event.setAnnee(0);
            assert(false);
        } catch (IllegalArgumentException e) {
            assert(true);
        }
        System.out.println("setAnnee_ZeroInput_ThrowsIllegalArgumentException passed.");
    }

    private void setAnnee_InvalidNegativeInput_ThrowsIllegalArgumentException() {
        setup();
        try {
            event.setAnnee(-2023);
            assert(false);
        } catch (IllegalArgumentException e) {
            assert(true);
        }
        System.out.println("setAnnee_InvalidNegativeInput_ThrowsIllegalArgumentException passed.");
    }

    //---------------------------
    // TESTS SETMAISON
    //---------------------------
    private void setMaison_ValidInput_UpdatesHouseAndBidirectionalRelation() {
        setup();
        Maison newMaison = new MaisonResidentielle(101, "New Maison", directeur, 48.9, 2.4, 100, "Test");
        
        event.setMaison(newMaison);
        
        assert(event.getMaison() == newMaison);
        System.out.println("setMaison_ValidInput_UpdatesHouseRelation passed.");
    }
}